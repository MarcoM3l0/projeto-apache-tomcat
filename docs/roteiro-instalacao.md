# Roteiro de instalação

> Documento inicial. Preencher e validar os comandos no ambiente real da VM antes de considerar este roteiro concluído. Os comandos podem variar conforme a versão do Rocky Linux e a origem dos pacotes.

## 1. Preparação da máquina virtual — Eric
Registrar:
- Hipervisor e versão.
- Imagem e versão do Rocky Linux.
- CPU, memória e disco.
- Tipo de rede e endereço IP.
- Nome do host.

A VM deve estar instalada, inicializada e acessível antes de começar a configuração dos servidores por Isabelle e Vitório.

## 2. Atualização do sistema — Eric
Registrar os comandos utilizados para atualizar os pacotes e reiniciar a VM, se necessário. Informar aos demais integrantes quando o ambiente estiver disponível.

## 3. Configuração dos componentes — atividades paralelas

Após a preparação da VM, as atividades de instalação dos servidores podem ocorrer em paralelo. O desenvolvimento da aplicação Java também pode ocorrer paralelamente, independentemente da conclusão dessas instalações.

### 3.1. Instalação do Java e configuração do Tomcat — Vitório
- Consultar a compatibilidade entre a versão do Tomcat escolhida e as versões Java suportadas.
- Instalar o JDK selecionado.
- Verificar `java -version` e `javac -version`, quando o compilador estiver instalado.
- Registrar pacote, versão e origem.
- Definir versão e método de instalação do Tomcat.
- Criar usuário de serviço sem privilégios administrativos.
- Definir diretórios e permissões.
- Configurar a porta e a interface de escuta.
- Criar e validar a unidade systemd, se a instalação escolhida não fornecer uma adequada.
- Habilitar e iniciar o serviço.
- Verificar estado e logs.

### 3.2. Instalação e configuração do Apache HTTP Server — Isabelle
- Instalar o pacote apropriado para Rocky Linux.
- Verificar a versão instalada.
- Habilitar os módulos necessários ao proxy HTTP.
- Preparar a configuração do Virtual Host e as regras de proxy, considerando o endereço e a porta definidos para o Tomcat.
- Validar a sintaxe antes de recarregar o serviço.
- Iniciar e habilitar o serviço.

### 3.3. Desenvolvimento da aplicação Java — Mayson
- Definir a funcionalidade mínima da aplicação demonstrativa.
- Desenvolver e testar a aplicação.
- Registrar a estrutura do projeto e as dependências utilizadas.
- Fornecer o código-fonte e as instruções para compilação/empacotamento.
- Disponibilizar o artefato e o contexto de implantação necessários ao responsável pela integração.

## 4. Integração dos componentes — João Victor Nunes

Esta etapa depende da conclusão das atividades de Isabelle, Vitório e Mayson.

- Confirmar que o Apache HTTP Server e o Tomcat estão instalados e iniciam corretamente.
- Confirmar a porta e a interface de escuta configuradas no Tomcat.
- Implantar a aplicação Java no Tomcat, caso ainda não tenha sido implantada.
- Configurar o Apache HTTP Server como proxy reverso para o Tomcat.
- Validar a sintaxe da configuração do Apache antes de recarregar o serviço.
- Testar o acesso à aplicação por meio do endereço publicado pelo Apache.
- Registrar os arquivos alterados e os ajustes necessários.

## 5. Firewall e rede

- Identificar as portas efetivamente utilizadas.
- Liberar somente as portas necessárias à demonstração.
- Manter a porta do Tomcat restrita à interface local quando o proxy estiver no mesmo host.
- Registrar comandos e regras aplicadas.
- Documentar eventuais regras de encaminhamento de portas configuradas no hipervisor para acesso à VM.

## 6. Testes e evidências — Jhonatan

Iniciar após a integração dos componentes:
- Verificar o estado dos serviços.
- Testar o Tomcat localmente.
- Testar o endereço publicado pelo Apache.
- Confirmar que a aplicação Java responde corretamente pelo proxy reverso.
- Consultar logs em caso de falha.
- Registrar os resultados e salvar evidências em `../evidencias/`.

## 7. Consolidação e revisão — José Marco e grupo

- Conferir se as atividades e configurações estão documentadas.
- Verificar se as evidências correspondem aos testes executados.
- Conferir os links dos vídeos individuais em `../videos/links.md`.
- Revisar o README e os documentos do repositório.
- Atualizar o controle do projeto com os status reais.

## 8. Registro obrigatório

Para cada procedimento, registrar:
- Responsável.
- Objetivo.
- Pré-requisitos/dependências.
- Comandos executados.
- Arquivos alterados.
- Resultado esperado.
- Resultado obtido.
- Evidência.
- Problemas e soluções.

## Referências oficiais
- Rocky Linux: https://docs.rockylinux.org/
- Apache HTTP Server: https://httpd.apache.org/docs/
- Apache Tomcat: https://tomcat.apache.org/
- OpenJDK: https://openjdk.org/
