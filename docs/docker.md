# Ambiente com Docker Compose

Este documento descreve o ambiente definido em [`docker-compose.yml`](../docker-compose.yml): quais serviços existem, como eles se comunicam e onde cada responsável deve fazer sua parte.

O compose entrega apenas a estrutura (serviços, redes e volumes). Os arquivos de configuração começam **vazios** e devem ser preenchidos por quem cuida de cada serviço.

## Arquitetura

```text
Navegador ──:80──▶ apache ──[external]──▶ tomcat ──[internal]──▶ app
```

| Serviço | Imagem | Porta | Redes | Situação |
|---|---|---|---|---|
| `apache` | `httpd:2.4` | 80, publicada no host | `external` | ativo |
| `tomcat` | `tomcat:10.1-jdk17` | 8080, só dentro das redes | `external`, `internal` | ativo |
| `app` | build de `./application` | definida pelo Dockerfile | `internal` | comentado, aguardando o Dockerfile |

## Redes

| Rede | Membros | Finalidade |
|---|---|---|
| `external` | apache, tomcat | O Apache encaminha as requisições ao Tomcat. |
| `internal` | tomcat, app | O Tomcat se comunica com a aplicação Java. Rede marcada como `internal: true`, ou seja, sem acesso à internet. |

Consequências:

- O **Tomcat** é o único serviço presente nas duas redes.
- O **app** não enxerga o Apache: o nome `apache` nem resolve dentro dele.
- O **Tomcat** não tem porta publicada no host. Ele só é acessado pelo Apache, como prevê o [`arquitetura.md`](arquitetura.md).
- Dentro das redes, os serviços se acham pelo nome do serviço, por exemplo `http://tomcat:8080`.

## Arquivos de configuração

| Arquivo no repositório | Montado em | Responsável | Status no compose |
|---|---|---|---|
| `configuration/apache/proxy.conf` | `/usr/local/apache2/conf.d/proxy.conf` | Apache | montado |
| `configuration/tomcat/setenv.sh` | `/usr/local/tomcat/bin/setenv.sh` | Tomcat | montado |
| `configuration/tomcat/server.xml` | `/usr/local/tomcat/conf/server.xml` | Tomcat | **comentado** |
| `application/Dockerfile` | — (build do serviço `app`) | Aplicação Java | **a criar** |

Todos são montados como somente leitura (`:ro`). Depois de alterar um arquivo, reinicie o serviço correspondente.

### Apache: `configuration/apache/proxy.conf`

- O Apache sobe com o `httpd.conf` padrão da imagem e, além dele, carrega todo arquivo `.conf` de `conf.d/`. Isso é feito pela opção `-c "IncludeOptional conf.d/*.conf"` no `command` do serviço.
- Com o arquivo vazio, o Apache sobe normalmente e mostra a página padrão.
- Neste arquivo deve ficar a configuração do proxy reverso, com destino `http://tomcat:8080`.
- Os módulos de proxy (`mod_proxy` e `mod_proxy_http`) vêm **desativados** no `httpd.conf` da imagem. Eles precisam ser carregados com `LoadModule` dentro deste mesmo arquivo.

Para validar a sintaxe:

```bash
docker compose exec apache httpd -t
```

### Tomcat: `configuration/tomcat/setenv.sh`

- Este arquivo é lido pelo `catalina.sh` na inicialização.
- É o lugar de variáveis de ambiente e opções de JVM, como `CATALINA_OPTS` e `JAVA_OPTS`.
- Vazio, não interfere em nada.

### Tomcat: `configuration/tomcat/server.xml`

- Um `server.xml` vazio impede o Tomcat de iniciar. Por isso a linha que monta o arquivo está **comentada** no compose.
- Quando o arquivo estiver completo, descomente esta linha no serviço `tomcat`:

  ```yaml
  - ./configuration/tomcat/server.xml:/usr/local/tomcat/conf/server.xml:ro
  ```

- Um bom ponto de partida é o arquivo original da imagem:

  ```bash
  docker run --rm tomcat:10.1-jdk17 cat /usr/local/tomcat/conf/server.xml
  ```

### Aplicação Java: `application/Dockerfile`

1. Crie o `Dockerfile` em `application/Dockerfile`. O contexto de build é a pasta `application/`.
2. No `docker-compose.yml`, descomente o bloco do serviço `app`.
3. Mantenha o serviço apenas na rede `internal`.

Lembre que a rede `internal` não tem acesso à internet quando o ambiente está rodando. As dependências devem ser baixadas durante o **build**, não na execução.

## Uso

Subir o ambiente:

```bash
docker compose up -d
```

Ver o estado dos serviços:

```bash
docker compose ps
```

Acompanhar os logs:

```bash
docker compose logs -f
```

Reiniciar um serviço depois de mudar sua configuração:

```bash
docker compose restart apache
```

Derrubar o ambiente:

```bash
docker compose down
```

Se a porta 80 do host estiver ocupada, escolha outra:

```bash
APACHE_PORT=8081 docker compose up -d
```

## Verificação da comunicação

Do Apache para o Tomcat (deve responder; enquanto não houver aplicação, o Tomcat devolve 404):

```bash
docker compose exec apache bash -c 'exec 3<>/dev/tcp/tomcat/8080 && printf "GET / HTTP/1.0\r\n\r\n" >&3 && head -1 <&3'
```

Isolamento da rede `internal`: um container nela alcança o Tomcat, mas não o Apache.

```bash
docker run --rm --network projeto-apache-tomcat_internal httpd:2.4 bash -c 'getent hosts tomcat; getent hosts apache || echo "apache inacessível"'
```

O nome da rede leva como prefixo o nome da pasta do projeto, aqui `projeto-apache-tomcat_`. Confira o nome real com `docker network ls`.
