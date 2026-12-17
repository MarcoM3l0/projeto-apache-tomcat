# Arquitetura da solução

## Visão geral
A solução utiliza dois componentes distintos:

- **Apache HTTP Server:** servidor web que recebe as requisições dos clientes e atua como proxy reverso.
- **Apache Tomcat:** servidor/contêiner web Java que executa a aplicação implantada.

## Fluxo previsto
1. O cliente acessa o endereço do servidor por HTTP (e HTTPS, caso TLS seja configurado).
2. O Apache HTTP Server recebe a requisição.
3. Uma regra de proxy encaminha a requisição destinada à aplicação ao Tomcat.
4. O Tomcat processa a requisição e executa a aplicação Java.
5. A resposta retorna ao cliente por meio do Apache HTTP Server.

## Portas previstas
| Serviço | Porta prevista | Exposição |
|---|---:|---|
| Apache HTTP Server | 80/TCP | Acesso pelos clientes na rede de laboratório |
| Apache HTTP Server com TLS | 443/TCP | Opcional, se HTTPS for implementado |
| Apache Tomcat | 8080/TCP | Preferencialmente somente localhost |

As portas são uma proposta inicial e deverão ser confirmadas na configuração real. A porta 8080 não deve ser liberada externamente se o acesso ao Tomcat ocorrer exclusivamente pelo proxy reverso.

## Diagrama lógico
```text
[Cliente / Navegador]
        |
        | HTTP :80 (ou HTTPS :443)
        v
[Apache HTTP Server]
        |
        | Proxy reverso para 127.0.0.1:8080
        v
[Apache Tomcat]
        |
        v
[Aplicação Web Java]
```

## Componentes do sistema
- Rocky Linux na máquina virtual.
- OpenJDK/JDK compatível com a versão escolhida do Tomcat.
- Apache HTTP Server.
- Apache Tomcat.
- Aplicação web Java empacotada conforme a tecnologia escolhida.

## Decisões ainda pendentes
- Versões do JDK, Apache HTTP Server e Tomcat.
- Endereço IP e modo de rede da VM.
- Context path da aplicação.
- Uso ou não de HTTPS.
