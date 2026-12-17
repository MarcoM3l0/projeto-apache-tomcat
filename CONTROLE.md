# Controle do projeto

## Identificação
- **Projeto:** Apache HTTP Server integrado ao Apache Tomcat para aplicações Java
- **Disciplina:** Implantação e Administração de Servidores
- **Grupo:** 3
- **Responsável:** José Marco
- **Prazo informado:** 22/12/2026
- **Status geral:** Planejamento inicial

## Integrantes e frentes propostas
| Integrante | Frente proposta | Status |
|---|---|---|
| A definir | Pesquisa e documentação do Apache HTTP Server | A definir |
| A definir | Instalação e configuração do Tomcat | A definir |
| A definir | Aplicação web Java | A definir |
| A definir | Preparação do Rocky Linux e dependências | A definir |
| A definir | Integração Apache HTTP Server–Tomcat | A definir |
| A definir | Testes e evidências | A definir |
| A definir | Coordenação, integração, revisão e documentação geral | A definir |

A distribuição é uma proposta inicial e deve ser confirmada por todos os integrantes.

## Decisões técnicas
| ID | Decisão | Estado | Observações |
|---|---|---|---|
| D-01 | Utilizar Rocky Linux | Definida | Versão principal proposta: Rocky Linux 9 |
| D-02 | Executar em máquina virtual | Definida | VirtualBox. |
| D-03 | Instalação nativa no sistema | Definida | Serviços instalados diretamente no Linux. |
| D-04 | Não utilizar containers | A Definir | Docker/Podman e receitas de containers fora do escopo escolhido. |
| D-05 | Integrar Apache HTTP Server e Tomcat | Definida | Apache como entrada web/proxy reverso; Tomcat executa a aplicação. |
| D-06 | Tomcat escutando em interface local | Proposta | Confirmar na configuração e nos testes. |
| D-07 | Versões de Java, Apache e Tomcat | Pendente | Definir após verificar compatibilidade e disponibilidade nos repositórios/fontes oficiais. |

## Etapas e acompanhamento
| Etapa | Entrega | Responsável | Status |
|---|---|---|---|
| 1 | Planejamento, repositório e VM | Grupo  | Em planejamento |
| 2 | Instalação do Java e Tomcat | A Definir | Pendente |
| 3 | Instalação e configuração do Apache HTTP Server | A Definir | Pendente |
| 4 | Aplicação Java de demonstração | A Definir | Pendente |
| 5 | Integração dos serviços | A Definir | Pendente |
| 6 | Preparação do sistema e apoio à implantação | A Definir | Pendente |
| 7 | Testes, evidências e validação | A Definir | Pendente |
| 8 | Revisão final, vídeos e entrega | Grupo  | Pendente |



## Pendências prioritárias
- [ ] Definir CPU, RAM e disco da VM.
- [ ] Validar versões compatíveis de JDK e Tomcat.
- [ ] Definir aplicação demonstrativa e funcionalidades.
- [ ] Confirmar a divisão de tarefas com os integrantes.
- [ ] Definir como os vídeos serão hospedados e vinculados.

## Critérios para marcar uma etapa como concluída
Uma etapa só deve ser marcada como concluída quando:
1. A atividade tiver sido executada.
2. Os comandos e configurações relevantes estiverem documentados.
3. Os testes previstos tiverem sido realizados.
4. As evidências correspondentes estiverem no repositório.
5. O responsável tiver revisado a entrega.

## Histórico de atualização
| Data | Responsável | Alteração |
|---|---|---|
| 2026-12-16 | José Marco | Criação da estrutura documental inicial. |
