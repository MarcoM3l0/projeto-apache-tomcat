# Arquivos montados pelo Compose

| Arquivo | Destino | Uso |
|---|---|---|
| [proxy.conf](apache/proxy.conf) | `/usr/local/apache2/conf.d/proxy.conf` | Proxy de Isabelle, somente leitura |
| [setenv.sh](tomcat/setenv.sh) | `/usr/local/tomcat/bin/setenv.sh` | JVM configurada por Vitório, somente leitura |
| [server.xml](tomcat/server.xml) | `/usr/local/tomcat/conf/server.xml` | Arquivo vazio, montagem comentada |

[systemd/1.txt](systemd/1.txt) é um marcador vazio da estrutura inicial. Consulte a [validação](../docs/configuracao.md).
