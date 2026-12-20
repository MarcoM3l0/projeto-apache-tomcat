# Controle do projeto

## Identificação
- **Projeto:** Apache HTTP Server integrado ao Apache Tomcat para aplicações Java
- **Disciplina:** Implantação e Administração de Servidores
- **Grupo:** 3
- **Responsável:** José Marco
- **Prazo informado:** 22/12/2026
- **Status geral:** Planejamento inicial

## Integrantes e frentes propostas
| Integrante | Frente proposta | Dependência principal | Status |
|---|---|---|---|
| Eric | Preparação da VM e instalação do Rocky Linux | Nenhuma; etapa inicial | A definir |
| Vitório | Instalação e configuração do Tomcat | VM preparada por Eric | A definir |
| Isabelle | Instalação e configuração do Apache HTTP Server | VM preparada por Eric | A definir |
| Mayson | Desenvolvimento da aplicação Java | Pode iniciar em paralelo, sem depender da VM | A definir |
| João Victor Nunes | Integração Apache HTTP Server–Tomcat | Entregas de Isabelle, Vitório e Mayson | A definir |
| Jhonatan | Testes e evidências | Integração concluída por João Victor | A definir |
| José Marco | Coordenação, GitHub, documentação e consolidação | Acompanha todas as etapas; revisão final após as entregas | A definir |


## Decisões técnicas
| ID | Decisão | Estado | Observações |
|---|---|---|---|
| D-01 | Utilizar Rocky Linux | Definida | Versão principal proposta: Rocky Linux 9. |
| D-02 | Executar em máquina virtual | Definida | VirtualBox |
| D-03 | Instalação nativa no sistema | Definida | Serviços instalados diretamente no Linux. |
| D-04 | Containers | Definida | Docker-compose. |
| D-05 | Integrar Apache HTTP Server e Tomcat | Definida | Apache como entrada web/proxy reverso; Tomcat executa a aplicação. |
| D-06 | Tomcat escutando em interface local | Proposta | Confirmar na configuração e nos testes; evitar exposição desnecessária da porta 8080. |
| D-07 | Versões de Java, Apache e Tomcat | Pendente | Definir após verificar compatibilidade e disponibilidade nos repositórios/fontes oficiais. |

## Ordem de execução e acompanhamento

As atividades abaixo respeitam as dependências. As etapas 2A, 2B e 2C podem ser realizadas em paralelo, observadas as condições indicadas.

| Etapa | Entrega | Responsável | Depende de | Status |
|---|---|---|---|---|
| 1 | Preparação da VM e instalação do Rocky Linux | Eric | Nenhuma | Pendente |
| 2A | Instalação e configuração do Java/Tomcat | Vitório | Etapa 1 | Pendente |
| 2B | Instalação e configuração do Apache HTTP Server | Isabelle | Etapa 1 | Pendente |
| 2C | Desenvolvimento e entrega da aplicação Java | Mayson | Nenhuma; pode ocorrer em paralelo às etapas 1, 2A e 2B | Pendente |
| 3 | Integração Apache HTTP Server, Tomcat e aplicação | João Victor Nunes | Etapas 2A, 2B e 2C | Pendente |
| 4 | Testes integrados e registro das evidências | Jhonatan | Etapa 3 | Pendente |
| 5 | Revisão documental, vídeos e consolidação da entrega | José Marco / todos | Entregas e evidências das etapas anteriores | Pendente |
