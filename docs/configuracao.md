# Configuração dos serviços

## Objetivo
Documentar as configurações efetivamente utilizadas no Apache HTTP Server, Apache Tomcat, Java e sistema operacional.

## Apache HTTP Server

### Ambiente Docker Compose
| Item | Valor |
|---|---|
| Imagem | `httpd:2.4` |
| Porta publicada | `80` (ajustável com `APACHE_PORT`) |
| Arquivo de configuração | [`configuration/apache/proxy.conf`](../configuration/apache/proxy.conf) |
| Montagem no container | `/usr/local/apache2/conf.d/proxy.conf` (somente leitura) |
| Carregamento | `IncludeOptional conf.d/*.conf` via `command` do serviço `apache` |

### Módulos habilitados
Carregados em `proxy.conf` (na imagem oficial vêm desativados no `httpd.conf` padrão):

- `mod_proxy` (`proxy_module`)
- `mod_proxy_http` (`proxy_http_module`)

### Diretivas principais
- `ServerName localhost`
- Destino do proxy: `http://tomcat:8080` (nome do serviço na rede Docker `external`)
- `ProxyRequests Off`, `ProxyPreserveHost On`, `ProxyPass /` e `ProxyPassReverse /`
- Acesso ao backend: `<Proxy *> Require all granted`

Observação: o aviso AH00558 pode ainda aparecer no `httpd -t` porque o `conf.d` é incluído via `-c` depois da checagem inicial do Apache. Não impede o proxy de funcionar.

### Validação e recarga
```bash
docker compose up -d
docker compose exec apache httpd -t
docker compose restart apache
```

Comandos úteis para conferir o encaminhamento (enquanto não houver aplicação implantada, o Tomcat pode responder 404):

```bash
curl -I http://localhost/
docker compose exec apache bash -c 'exec 3<>/dev/tcp/tomcat/8080 && printf "GET / HTTP/1.0\r\n\r\n" >&3 && head -1 <&3'
```

## Apache Tomcat
Registrar:
- Versão.
- Diretório de instalação.
- Usuário e grupo do serviço.
- Arquivos de configuração alterados.
- Porta e interface de escuta.
- Unidade systemd.
- Diretório de implantação da aplicação.
- Logs.

## Java
Registrar:
- Distribuição e versão do JDK.
- Método de instalação.
- Variáveis de ambiente configuradas, se houver.
- Saída de `java -version`.

## Sistema operacional
Registrar:
- Versão do Rocky Linux.
- Regras de firewall.
- Usuários e permissões relevantes.
- Serviços habilitados.
- Atualizações aplicadas.
