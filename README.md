# Apache com Java (Tomcat)

Projeto da disciplina **Implantação e Administração de Servidores**.

## Objetivo
Implantar e configurar, em uma máquina virtual com Rocky Linux, um ambiente nativo composto pelo Apache HTTP Server e pelo Apache Tomcat, integrados para disponibilizar uma aplicação web desenvolvida em Java.

## Integrantes
- Isabelle
- Vitório
- Mayson
- Eric
- João Victor Nunes
- Jhonatan
- José Marco

## Escopo
- Instalação e administração nativa dos serviços no Rocky Linux.
- Configuração do Apache HTTP Server como servidor web e proxy reverso.
- Configuração do Apache Tomcat para executar a aplicação Java.
- Desenvolvimento, empacotamento e implantação de uma aplicação web demonstrativa.
- Testes, evidências e documentação reproduzível.

## Arquitetura resumida
`Navegador → Apache HTTP Server (80/443) → Tomcat (8080, acesso local) → Aplicação Java`

As portas e a topologia definitivas deverão ser confirmadas durante a implantação. A porta do Tomcat não deverá ficar exposta externamente sem justificativa técnica.

## Como acompanhar
Consulte `CONTROLE.md` para verificar etapas, responsáveis, decisões e pendências. As instruções de instalação serão registradas em [`docs/roteiro-instalacao.md`](docs/roteiro-instalacao.md).

## Situação
Planejamento inicial. Nenhuma instalação ou teste deve ser considerado concluído até que haja evidência registrada.
