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

### Validação e recarga

Na raiz, com os serviços iniciados pelo [roteiro principal](../README.md), valide a sintaxe e os módulos com a inclusão usada pelo Compose. Após alterações no proxy, reinicie o Apache se a validação passar.

```bash
docker compose exec apache httpd -t -c 'IncludeOptional conf.d/*.conf'
docker compose exec apache httpd -M -c 'IncludeOptional conf.d/*.conf'
docker compose restart apache
```

Confirme o encaminhamento em `/demo/`. O teste isolado `httpd -t` omite o argumento adicional de inicialização.

## Apache Tomcat e Java

O [Dockerfile](../application/Dockerfile) usa Maven com JDK 17 e gera a imagem final a partir de `tomcat:10.1-jdk17`. O [script de Vitório](../configuration/tomcat/setenv.sh) define heap e fuso horário. Confira a JVM com `docker compose exec tomcat java -version` e os argumentos com `docker compose top tomcat`.

Consulte as [montagens](../configuration/README.md). A operação dos serviços usa Compose. O sistema do host, suas permissões e regras de firewall dependem do ambiente escolhido.
