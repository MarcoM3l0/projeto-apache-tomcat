# Apache HTTP Server e Tomcat com Docker Compose

**Grupo 3 · Implantação e Administração de Servidores**

O Apache recebe requisições HTTP e encaminha o caminho completo ao Tomcat. A aplicação Java fica em **[/demo/](http://localhost/demo/)**. O build do Tomcat já inclui a aplicação.

```text
Navegador → host:80 → apache:80 → tomcat:8080/demo/ → SomaServlet
                       └────── rede external ──────┘
```

## 1. Preparar o ambiente

**Éric Santos** criou o [Compose](docker-compose.yml) e documentou o [ambiente Docker](docs/docker.md). **José Marco** consolidou este roteiro e mantém o [controle](CONTROLE.md), o [planejamento](docs/planejamento.md) e a [divisão de responsabilidades](docs/integrantes.md).

Use Git, Docker com contêineres Linux, Compose v2 e acesso às imagens e às dependências Maven no primeiro build. O JDK e o Maven usados na compilação vêm da imagem de build. Se já tiver o projeto, abra o terminal na raiz e pule o clone.

```bash
git clone https://github.com/MarcoM3l0/projeto-apache-tomcat.git
cd projeto-apache-tomcat
```

Confira o cliente e o servidor Docker, a versão do Compose e os finais de linha do script Linux, nessa ordem.

```bash
docker version
docker compose version
git ls-files --eol configuration/tomcat/setenv.sh
```

Se aparecer `w/crlf`, salve [setenv.sh](configuration/tomcat/setenv.sh) com finais de linha **LF** antes de iniciar. O caractere de retorno pode entrar nas opções da JVM.

Verifique se os nomes de contêiner `apache` e `tomcat` estão disponíveis ou pertencem a este projeto. A porta padrão é 80. Se estiver ocupada, defina `$env:APACHE_PORT='8081'` no PowerShell ou `export APACHE_PORT=8081` no Bash e use `http://localhost:8081/demo/` nos exemplos. Execute os comandos seguintes no mesmo terminal.

## 2. Conferir a configuração dos servidores

```bash
docker compose config
```

O comando resolve as variáveis e exibe a configuração efetiva. Confira os dois serviços, a porta publicada e as montagens somente leitura.

| Responsável e arquivo | Função no ambiente |
|---|---|
| Éric Santos · [docker-compose.yml](docker-compose.yml) | Define os serviços, as redes bridge e a política `unless-stopped`. Ambos usam `external`. Só o Tomcat participa também de `internal`, marcada com `internal: true`. |
| Vitório Mota · [setenv.sh](configuration/tomcat/setenv.sh) | Montado em `/usr/local/tomcat/bin/setenv.sh`. Exporta `CATALINA_OPTS` com heap inicial de 256 MiB, máximo de 512 MiB e fuso `America/Sao_Paulo`. |
| Isabelle Saahirah · [proxy.conf](configuration/apache/proxy.conf) | Montado em `/usr/local/apache2/conf.d/proxy.conf`. O Apache `httpd:2.4` carrega o arquivo por `IncludeOptional conf.d/*.conf`. Habilita `mod_proxy` e `mod_proxy_http`, desliga o proxy direto, preserva o Host e encaminha `/` a `http://tomcat:8080/` com `ProxyPass` e `ProxyPassReverse`. |

O Tomcat declara 8080 apenas na rede Docker. O [server.xml](configuration/tomcat/server.xml) vazio foi reservado por Éric e sua montagem permanece comentada. O Tomcat usa o XML da imagem. A [pasta de configuração](configuration/README.md) não fornece unidade systemd. Veja a [arquitetura](docs/arquitetura.md) e as [diretivas do Apache](docs/configuracao.md).

## 3. Compilar e iniciar a aplicação

**Mayson Petherson** desenvolveu a [aplicação](application/README.md). O [pom.xml](application/pom.xml) define Java 17, Jakarta Servlet 6.0 fornecida pelo servidor e saída `target/demo.war`. O [SomaServlet.java](application/src/main/java/br/demo/SomaServlet.java) atende GET na raiz do contexto.

**João Victor Nunes** integrou a aplicação no [Dockerfile](application/Dockerfile) e alterou o serviço `tomcat` no [Compose](docker-compose.yml) para `build: ./application`. Execute na raiz:

```bash
docker compose up -d --build
```

1. O Docker usa `application/` como contexto. A etapa `maven:3.9-eclipse-temurin-17` copia o POM e `src/` para `/app` e executa `mvn -B clean package`.
2. A etapa final usa `tomcat:10.1-jdk17` e copia `/app/target/demo.war` para `/usr/local/tomcat/webapps/demo.war`. O WAR fica na imagem. A pasta `target/` local não é necessária.
3. O Compose inicia os serviços em segundo plano. `depends_on` ordena a inicialização do Tomcat antes do Apache. Aguarde o Tomcat publicar o contexto `/demo/`.

A [integração](docs/integracao.md) descreve a mudança do PR #6. Não há terceiro serviço `app` nem etapa manual de cópia do WAR.

## 4. Conferir o funcionamento

**José Marco** pode demonstrar a integração com as verificações abaixo. Elas são independentes do registro de testes do grupo.

```bash
docker compose ps -a
docker compose port apache 80
docker compose logs --tail=100 tomcat
docker compose exec tomcat java -version
docker compose exec apache httpd -t -c 'IncludeOptional conf.d/*.conf'
docker compose exec apache httpd -M -c 'IncludeOptional conf.d/*.conf'
```

- `ps` mostra o estado dos dois contêineres. `port` informa a porta do host usada pelo Apache.
- `logs` permite conferir a implantação de `demo.war` e identificar erros de inicialização. `java -version` consulta a JVM do Tomcat.
- `httpd -t` verifica a sintaxe e `httpd -M` lista os módulos. A opção `-c` repete a inclusão usada na inicialização. Procure `Syntax OK`, `proxy_module` e `proxy_http_module`.

Abra a página pelo Apache ou execute os GETs abaixo. No PowerShell, use `curl.exe` no lugar de `curl`. A opção `-i` mostra também o status e os cabeçalhos.

```bash
curl -i 'http://localhost/demo/'
curl -i 'http://localhost/demo/?a=2&b=3'
curl -i 'http://localhost/demo/?a=x&b=3'
```

| Entrada | Resposta esperada pelo código |
|---|---|
| Sem parâmetros ou faltando um deles | HTTP 200 e formulário |
| Dois inteiros válidos para `Long.parseLong` | HTTP 200 e `Resultado: Hello world`. Apesar do botão “Somar”, o servlet não calcula a soma. |
| Ambos presentes e um inválido | HTTP 400 e `Digite dois números inteiros válidos.` |

Um 404 em `/` não verifica o servlet. Em `/demo/`, confira os logs e `docker compose exec tomcat ls -l /usr/local/tomcat/webapps` para localizar o WAR. Para 502 ou 503, confira a disponibilidade do Tomcat e a rede compartilhada.

## 5. Administrar e encerrar

**Éric** responde pelo ambiente, **Vitório** pelo Tomcat e **Isabelle** pelo Apache. Consulte o [guia de administração](docs/administracao-servidores.md).

| Comando na raiz | Finalidade |
|---|---|
| `docker compose logs -f apache tomcat` | Acompanhar requisições e mensagens dos servidores. Ctrl+C encerra a leitura. |
| `docker compose top` | Ver processos e conferir opções da JVM. |
| `docker compose restart apache` | Recarregar o proxy após validar a sintaxe. |
| `docker compose restart tomcat` | Aplicar alterações no script de ambiente montado. |
| `docker compose up -d --build` | Reconstruir a imagem após mudanças no código, POM ou Dockerfile e aplicar mudanças no Compose. |
| `docker compose stop` e `docker compose start` | Parar e retomar os contêineres existentes. |
| `docker compose down` | Encerrar e remover contêineres e redes do projeto ao terminar a demonstração. |

## Referência de Uso de IA

Ferramentas de inteligência artificial (Gemini e Codex ChatGPT) foram utilizadas como apoio à revisão, à organização e à consolidação da documentação técnica do projeto.
