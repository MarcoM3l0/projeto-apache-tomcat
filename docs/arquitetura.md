# Arquitetura da solução

```text
Cliente HTTP → host (APACHE_PORT, padrão 80) → apache:80
                                               ↓ rede external
                                         tomcat:8080 → /demo/
```

O [Compose](../docker-compose.yml) define duas redes bridge. `external` é o nome da rede compartilhada pelos dois serviços. `internal` tem `internal: true` e apenas o Tomcat conectado na configuração ativa. O [Dockerfile](../application/Dockerfile) gera o WAR e o inclui na imagem do Tomcat. A aplicação executa nesse mesmo serviço.

O Apache encaminha `/` e seus subcaminhos a `http://tomcat:8080/`. Dentro do Apache, `127.0.0.1` aponta para o próprio contêiner. O Tomcat declara `expose` sem publicação de porta no host. O Apache depende de `tomcat` para a ordem de início, sem verificação de prontidão. Não há TLS ou publicação de 443.

Rocky Linux 9 em VM VirtualBox era a proposta inicial. Sistema, IP, rede da VM e regras de acesso do ambiente de entrega precisam de registro.
