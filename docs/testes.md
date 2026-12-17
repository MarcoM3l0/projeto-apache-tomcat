# Plano de testes

## Objetivo
Verificar a instalação, operação e integração entre Apache HTTP Server, Tomcat e a aplicação Java.

## Casos de teste
| ID | Verificação | Resultado esperado | Resultado |
|---|---|---|---|
| T-01 | Versão do Java | JDK instalado e versão identificada | Pendente |
| T-02 | Estado do Tomcat | Serviço ativo | Pendente |
| T-03 | Acesso local ao Tomcat | Resposta HTTP esperada na porta configurada | Pendente |
| T-04 | Estado do Apache HTTP Server | Serviço ativo | Pendente |
| T-05 | Validação da configuração Apache | Sintaxe válida | Pendente |
| T-06 | Acesso à aplicação pelo Apache | Aplicação responde pelo endereço público do Apache | Pendente |
| T-07 | Restrição da porta do Tomcat | Porta não exposta externamente, conforme arquitetura | Pendente |
| T-08 | Reinicialização da VM | Serviços iniciam conforme configuração | Pendente |
| T-09 | Consulta de logs | Logs disponíveis para diagnóstico | Pendente |

## Evidências
Salvar capturas de tela, saídas de terminal e respostas HTTP em `../evidencias/`, identificando o caso de teste correspondente.