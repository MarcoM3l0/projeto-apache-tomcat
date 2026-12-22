# Aplicação Java de demonstração

Aplicação web simples (recebe dois números e responde "Hello world") para validar a implantação no Apache Tomcat.

## Definições

| Item | Escolha |
|---|---|
| Tecnologia | Jakarta Servlet 6.0 |
| Tomcat | 10.1 |
| Java | 17 ou superior |
| Build | Maven, gerando um WAR |
| Context path | `/demo` (vem do nome do arquivo, `demo.war`) |

> No Tomcat 9 ou anterior esta aplicação **não funciona**: essas versões usam
> os pacotes `javax.servlet`, e aqui são usados os `jakarta.servlet`.

## Funcionalidades

- Formulário para digitar dois números inteiros.
- Ao clicar em Somar, o resultado exibido é sempre "Hello world" (`/demo/?a=2&b=3`).
- Entrada inválida mostra uma mensagem de erro (HTTP 400).

## Compilar e empacotar

Requer JDK 17+ e Maven. Nesta pasta:

```bash
mvn clean package
```

O artefato é gerado em `target/demo.war`.

## Implantar no Tomcat

`CATALINA_HOME` é a pasta onde o Tomcat foi extraído.

```bash
cp target/demo.war "$CATALINA_HOME/webapps/"
"$CATALINA_HOME/bin/startup.sh"
```

Se o Tomcat já estiver rodando, basta copiar o WAR: a implantação é automática.

Acesse <http://localhost:8080/demo/>.

Para remover a aplicação, apague `webapps/demo.war`.

## Evidência de execução

```bash
curl -i "http://localhost:8080/demo/?a=2&b=3"
grep demo.war "$CATALINA_HOME"/logs/catalina.*.log
```

Resultado esperado: `HTTP/1.1 200`, a página com "Resultado: Hello world" e, no log, a linha
`Deployment of web application archive [.../demo.war] has finished`.

Anexe aqui a captura de tela da página aberta no navegador:

<!-- ![Aplicação em execução](evidencia.png) -->
