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

As responsabilidades e dependências entre as atividades estão descritas em [`docs/integrantes.md`](docs/integrantes.md).

## Escopo
- Instalação e administração nativa dos serviços no Rocky Linux.
- Configuração do Apache HTTP Server como servidor web e proxy reverso.
- Configuração do Apache Tomcat para executar a aplicação Java.
- Desenvolvimento, empacotamento e implantação de uma aplicação web demonstrativa.
- Testes, evidências e documentação reproduzível.

**Não fazem parte do escopo definido:** Docker, Podman ou outra implantação baseada em containers.

## Arquitetura resumida
`Navegador → Apache HTTP Server (80/443) → Tomcat (8080, acesso local) → Aplicação Java`

As portas e a topologia definitivas deverão ser confirmadas durante a implantação. A porta do Tomcat não deverá ficar exposta externamente sem justificativa técnica.

## Ordem de execução resumida
1. Eric prepara a VM com Rocky Linux.
2. Isabelle configura o Apache HTTP Server e Vitório configura o Tomcat; essas atividades podem ocorrer em paralelo após a preparação da VM.
3. Mayson desenvolve a aplicação Java em paralelo às configurações dos servidores.
4. João Victor Nunes realiza a integração, após receber as entregas de Isabelle, Vitório e Mayson.
5. Jhonatan executa os testes integrados e registra as evidências.
6. José Marco acompanha o projeto durante todas as etapas e consolida a documentação e a entrega final.

Consulte [`docs/planejamento.md`](docs/planejamento.md) para o fluxo detalhado e [`CONTROLE.md`](CONTROLE.md) para acompanhar status, responsáveis, decisões e pendências.


## Situação
Planejamento inicial. Nenhuma instalação ou teste deve ser considerado concluído até que haja evidência registrada.
