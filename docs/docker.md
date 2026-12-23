# Ambiente Docker Compose

Éric Santos definiu os serviços e redes em [docker-compose.yml](../docker-compose.yml). João Victor Nunes incorporou o [build da aplicação](../application/Dockerfile) ao serviço Tomcat no PR #6.

Siga o [roteiro completo](../README.md) para preparar o host, selecionar a porta e validar o proxy. Na raiz do projeto, o fluxo básico é

```bash
docker compose config
docker compose up -d --build
docker compose ps -a
docker compose logs --tail=100 apache tomcat
```

A configuração efetiva deve mostrar `apache` com `httpd:2.4` e `tomcat` com contexto de build em `application/`. O build inclui `demo.war` na imagem. Acesse [a aplicação](http://localhost/demo/) com a porta escolhida.

## Inspeção de rede e arquivos

- `docker network ls` lista as redes. Confira os nomes reais, pois o prefixo depende do projeto Compose.
- `docker inspect apache tomcat` mostra redes, montagens e portas. A rede `external` interliga os serviços e `internal` recebe apenas o Tomcat.
- `docker compose exec tomcat ls -l /usr/local/tomcat/webapps` permite localizar o WAR.
- `docker compose exec apache cat /usr/local/apache2/conf.d/proxy.conf` exibe as regras montadas.
- `docker compose down` remove os contêineres e as redes do projeto. A imagem construída conserva o WAR.

Consulte a [integração](integracao.md) e a [administração](administracao-servidores.md).
