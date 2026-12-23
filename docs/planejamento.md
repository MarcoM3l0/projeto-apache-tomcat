# Planejamento do projeto

## 1. Contexto
O projeto integra a disciplina Implantação e Administração de Servidores e tem como tema Apache com Java (Tomcat).

## 2. Objetivo geral
Implantar e configurar, em ambiente Linux virtualizado, o Apache HTTP Server e o Apache Tomcat, integrando-os para publicar uma aplicação web Java.

## 3. Escopo e sequência

O planejamento inicial previa Rocky Linux em VM e serviços nativos. O [Compose](../docker-compose.yml) passou a definir os servidores em contêineres. Confirmar a adequação acadêmica e registrar o ambiente de demonstração.

1. Identificar host, recursos, rede e ferramentas.
2. Validar Apache e Tomcat em paralelo. O build Maven pode ocorrer independentemente.
3. Construir a imagem do Tomcat com o WAR e demonstrar `/demo/` pelo Apache.
4. Registrar testes funcionais e administrativos, falhas e correções.
5. Consolidar a documentação e gravar os vídeos em paralelo à etapa de testes.

## 4. Critérios de passagem

Consultar [responsáveis e dependências](integrantes.md).

- A atividade de Eric deve disponibilizar um ambiente funcional e acessível aos responsáveis pelas configurações.
- Isabelle e Vitório devem documentar as configurações realizadas e informar os dados necessários à integração.
- Mayson deve entregar o código-fonte e as instruções para compilar/empacotar a aplicação.
- João Victor integrou a compilação e a implantação no [Dockerfile](../application/Dockerfile).
- A frente de testes de Jhonatan tem [roteiro próprio](testes.md).
- Cada integrante deve documentar sua contribuição e preparar seu vídeo individual de até dois minutos.

## 5. Acompanhamento
O status de cada atividade, as decisões e as pendências devem ser atualizados em [`../CONTROLE.md`](../CONTROLE.md). A divisão de responsabilidades é uma proposta de organização e deve ser confirmada pelos integrantes.

## 6. Prazo
A atividade escrita deve ser entregue até **22/12/2026**, conforme orientação informada pelo professor.

## 7. Critério de conclusão do grupo
O projeto será considerado concluído quando a aplicação estiver acessível pelo Apache HTTP Server, os serviços estiverem administráveis no Linux, os testes e evidências estiverem registrados e a documentação e os vídeos dos integrantes estiverem disponíveis no repositório.
