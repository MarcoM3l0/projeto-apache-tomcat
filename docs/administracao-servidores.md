# Administração dos servidores

Execute na raiz do projeto. Registre finalidade, comando e saída sem dados sensíveis.

| Operação | Comando |
|---|---|
| Estado e portas | `docker compose ps -a` e `docker compose port apache 80` |
| Processos | `docker compose top` |
| Logs | `docker compose logs --tail=100 apache tomcat` ou `docker compose logs -f` |
| CPU, memória e disco | `docker stats --no-stream apache tomcat` e `docker system df` |
| Parar e iniciar os existentes | `docker compose stop` e `docker compose start` |
| Reiniciar individualmente | `docker compose restart apache` ou `docker compose restart tomcat` |

Valide a [configuração](configuracao.md) antes de reiniciar. Ambos usam `restart: unless-stopped`. Para mudar a política, edite `restart` no Compose e reaplique com `docker compose up -d`. Verifique o início do Docker no host.

Em janela de manutenção, registre as imagens atuais com `docker compose images` e a revisão com `git rev-parse HEAD`. Para atualizar o Apache use `docker compose pull apache`. Para atualizar as imagens base do build use `docker compose build --pull tomcat`. Aplique com `docker compose up -d` e confira [o acesso HTTP](../README.md). O WAR está na imagem. Em caso de regressão, restaure as versões anteriores registradas.
