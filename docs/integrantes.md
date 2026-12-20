# Integrantes, responsabilidades e dependências

## Apache com Java (Tomcat)

A divisão abaixo organiza as responsabilidades e indica quais entregas precisam estar concluídas antes que outra atividade possa avançar. As atividades sem dependência direta podem ocorrer simultaneamente.

| Integrante | Responsabilidade | Depende de | Entregáveis esperados |
|---|---|---|---|
| Eric | Preparação da VM e instalação inicial do Rocky Linux | Nenhuma atividade; é a etapa inicial | VM funcional, parâmetros do ambiente e registros da instalação |
| Vitório | Instalação e configuração do Apache Tomcat | Eric disponibilizar a VM com Rocky Linux | Tomcat instalado e configurado, serviço administrável e instruções documentadas |
| Isabelle | Instalação e configuração do Apache HTTP Server | Eric disponibilizar a VM com Rocky Linux | Apache HTTP Server instalado e configurado, módulos necessários e instruções documentadas |
| Mayson | Desenvolvimento da aplicação Java demonstrativa | Nenhuma dependência técnica para iniciar; pode trabalhar em paralelo | Código-fonte, instruções de compilação/empacotamento e artefato necessário à implantação |
| João Victor Nunes | Integração do Apache HTTP Server com o Tomcat por proxy reverso | Isabelle, Vitório e Mayson concluírem e disponibilizarem suas entregas | Configuração do proxy reverso, integração funcional e documentação dos ajustes |
| Jhonatan | Testes de funcionamento e registro das evidências | João Victor Nunes concluir a integração | Plano/roteiro de testes, resultados, capturas de tela e registros de eventuais problemas |
| José Marco | Coordenação, organização do GitHub, documentação e consolidação geral | Acompanha todas as etapas; revisão final depende das entregas do grupo | Organização do repositório, acompanhamento das tarefas, revisão documental e consolidação da entrega |

## Ordem de execução

1. **Eric — Ambiente:** preparar a máquina virtual e instalar o Rocky Linux.
2. **Vitório, Isabelle e Mayson — Frentes paralelas:**
   - Vitório configura o Apache Tomcat após a VM estar pronta.
   - Isabelle configura o Apache HTTP Server após a VM estar pronta.
   - Mayson desenvolve a aplicação Java e pode iniciar antes ou durante a preparação do ambiente.
3. **João Victor Nunes — Integração:** aguardar as entregas de Vitório, Isabelle e Mayson para configurar e validar a comunicação entre os componentes.
4. **Jhonatan — Testes:** iniciar os testes integrados após a conclusão da integração.
5. **José Marco — Consolidação:** acompanhar o andamento desde o início; realizar a revisão final após a disponibilização das documentações, evidências e vídeos e o script final.
