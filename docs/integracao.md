# Integração Apache HTTP Server + Tomcat

**Responsável:** João Victor

O Apache já encaminhava as requisições ao Tomcat, mas o Tomcat subia vazio e a página respondia erro 404. A integração foi feita em dois arquivos, para que o Tomcat suba já com a aplicação Java:

| Arquivo | O que foi feito |
|---|---|
| `application/Dockerfile` | Criado |
| `docker-compose.yml` | Alterado |

```text
Navegador ──:80──▶ Apache ──proxy reverso──▶ Tomcat :8080 ──▶ aplicação em /demo
```

## 1. Arquivo criado: `application/Dockerfile`

Compila o código da aplicação e coloca o resultado dentro do Tomcat.

Para criar o arquivo, na pasta do projeto:

```bash
code application/Dockerfile
```

Conteúdo:

```dockerfile
# Etapa 1: compila a aplicação e gera o demo.war
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -B clean package

# Etapa 2: Tomcat com a aplicação implantada
FROM tomcat:10.1-jdk17
COPY --from=build /app/target/demo.war /usr/local/tomcat/webapps/demo.war
```

| Linha | O que faz |
|---|---|
| `FROM maven... AS build` | Usa uma imagem que já tem Maven e Java 17 |
| `WORKDIR /app` | Define a pasta de trabalho |
| `COPY pom.xml .` e `COPY src ./src` | Copiam a configuração e o código da aplicação |
| `RUN mvn -B clean package` | Compila e gera o `demo.war` |
| `FROM tomcat:10.1-jdk17` | Inicia a imagem final, com o Tomcat |
| `COPY --from=build ...` | Coloca o `demo.war` na `webapps`, a pasta que o Tomcat publica |

## 2. Arquivo alterado: `docker-compose.yml`

Para abrir o arquivo:

```bash
code docker-compose.yml
```

No serviço `tomcat`, a linha `image` foi trocada por `build`, para usar o `Dockerfile` criado.

Antes:

```yaml
  tomcat:
    image: tomcat:10.1-jdk17
```

Depois:

```yaml
  tomcat:
    build: ./application
```

O bloco comentado do serviço `app` foi removido, porque a aplicação roda dentro do Tomcat e não precisa de um contêiner separado.

## 3. Comandos para executar

Todos devem ser executados na pasta do projeto.

Desligar o ambiente anterior:

```bash
docker compose down
```

Montar a aplicação e ligar o Apache e o Tomcat:

```bash
docker compose up -d --build
```

Conferir se os dois serviços estão em execução:

```bash
docker compose ps
```

A aplicação fica disponível em <http://localhost/demo/>.
