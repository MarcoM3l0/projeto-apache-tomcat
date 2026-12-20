# Planejamento do projeto

## 1. Contexto
O projeto integra a disciplina Implantação e Administração de Servidores e tem como tema Apache com Java (Tomcat).

## 2. Objetivo geral
Implantar e configurar, em ambiente Linux virtualizado, o Apache HTTP Server e o Apache Tomcat, integrando-os para publicar uma aplicação web Java.

## 3. Objetivos específicos
- Preparar uma máquina virtual com Rocky Linux.
- Instalar e configurar o Java JDK.
- Instalar e administrar o Apache Tomcat.
- Instalar e configurar o Apache HTTP Server.
- Integrar os servidores por meio de proxy reverso.
- Desenvolver e implantar uma aplicação Java demonstrativa.
- Executar testes funcionais e administrativos.
- Documentar instalação, configuração, operação e resultados.

## 4. Escopo
A implantação será nativa, diretamente no Rocky Linux. Não serão utilizados Docker, Podman ou outros containers. O Apache HTTP Server receberá as requisições dos clientes e encaminhará as requisições destinadas à aplicação ao Tomcat.

## 5. Ordem de execução e dependências

As atividades foram organizadas considerando quais entregas precisam estar prontas antes do início de outra atividade. Sempre que não houver dependência direta, os integrantes poderão trabalhar em paralelo.

| Ordem | Atividade | Responsável | Depende de | Pode ocorrer em paralelo? |
|---|---|---|---|---|
| 1 | Preparar a máquina virtual e instalar o Rocky Linux | Eric | Nenhuma atividade | Não; é a base do ambiente |
| 2A | Instalar e configurar o Apache Tomcat e o serviço | Vitório | Etapa 1 concluída | Sim, com 2B e 2C |
| 2B | Instalar e configurar o Apache HTTP Server | Isabelle | Etapa 1 concluída | Sim, com 2A e 2C |
| 2C | Desenvolver a aplicação Java demonstrativa | Mayson | Nenhuma dependência técnica da VM para iniciar o desenvolvimento | Sim, com 1, 2A e 2B |
| 3 | Integrar Apache HTTP Server, Tomcat e aplicação por meio de proxy reverso | João Victor Nunes | Etapas 2A, 2B e 2C concluídas; ambiente da etapa 1 disponível | Não |
| 4 | Executar testes integrados e registrar evidências | Jhonatan | Etapa 3 concluída | Não |
| 5 | Revisar documentação, organizar os vídeos e consolidar a entrega | José Marco, com participação de todos | Entregas e evidências das etapas anteriores | A organização documental ocorre durante todo o projeto; a revisão final ocorre após as validações |

### 5.1. Fluxo resumido

1. **Eric:** prepara a VM e disponibiliza o Rocky Linux.
2. **Em paralelo:** Vitório configura o Tomcat; Isabelle configura o Apache HTTP Server; Mayson desenvolve a aplicação Java.
3. **João Victor Nunes:** integra os componentes quando as três entregas paralelas estiverem prontas.
4. **Jhonatan:** testa o funcionamento integrado e registra as evidências.
5. **José Marco:** acompanha todas as etapas, mantém o repositório organizado e realiza a consolidação e revisão final com o grupo.

### 5.2. Regras para passagem entre etapas
- A atividade de Eric deve disponibilizar uma VM funcional e acessível aos responsáveis pelas configurações.
- Isabelle e Vitório devem documentar as configurações realizadas e informar os dados necessários à integração.
- Mayson deve entregar o código-fonte e as instruções para compilar/empacotar a aplicação.
- João Victor só deve considerar a integração concluída após conseguir acessar a aplicação pelo Apache HTTP Server, com o encaminhamento ao Tomcat funcionando.
- Jhonatan deve registrar os resultados dos testes, inclusive eventuais falhas encontradas.
- Cada integrante deve documentar sua contribuição e preparar seu vídeo individual de até dois minutos.

## 6. Acompanhamento
O status de cada atividade, as decisões e as pendências devem ser atualizados em [`../CONTROLE.md`](../CONTROLE.md). A divisão de responsabilidades é uma proposta de organização e deve ser confirmada pelos integrantes.

## 7. Prazo
A atividade escrita deve ser entregue até **22/12/2026**, conforme orientação informada pelo professor.

## 8. Critério de conclusão
O projeto será considerado concluído quando a aplicação estiver acessível pelo Apache HTTP Server, os serviços estiverem administráveis no Linux, os testes e evidências estiverem registrados e a documentação e os vídeos dos integrantes estiverem disponíveis no repositório.
