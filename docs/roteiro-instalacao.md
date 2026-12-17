# Roteiro de instalação

> Documento inicial. Preencher e validar os comandos no ambiente real da VM antes de considerar este roteiro concluído. Os comandos podem variar conforme a versão do Rocky Linux e a origem dos pacotes.

## 1. Preparação da máquina virtual
Registrar:
- Hipervisor e versão.
- Imagem e versão do Rocky Linux.
- CPU, memória e disco.
- Tipo de rede e endereço IP.
- Nome do host.

## 2. Atualização do sistema
Registrar os comandos utilizados para atualizar os pacotes e reiniciar a VM, se necessário.

## 3. Instalação do Java
- Consultar a compatibilidade entre a versão do Tomcat escolhida e as versões Java suportadas.
- Instalar o JDK selecionado.
- Verificar `java -version` e `javac -version`, quando o compilador estiver instalado.
- Registrar pacote, versão e origem.

## 4. Instalação e configuração do Tomcat
- Definir versão e método de instalação.
- Criar usuário de serviço sem privilégios administrativos.
- Definir diretórios e permissões.
- Configurar a porta e a interface de escuta.
- Criar e validar a unidade systemd, se a instalação escolhida não fornecer uma adequada.
- Habilitar e iniciar o serviço.
- Verificar estado e logs.

## 5. Instalação e configuração do Apache HTTP Server
- Instalar o pacote apropriado para Rocky Linux.
- Verificar a versão instalada.
- Habilitar os módulos necessários ao proxy HTTP.
- Configurar Virtual Host e regras de proxy.
- Validar a sintaxe antes de recarregar o serviço.
- Iniciar e habilitar o serviço.

## 6. Firewall
- Identificar as portas efetivamente utilizadas.
- Liberar somente as portas necessárias à demonstração.
- Manter a porta do Tomcat restrita à interface local quando o proxy estiver no mesmo host.
- Registrar comandos e regras aplicadas.

## 7. Implantação da aplicação
- Compilar e empacotar a aplicação.
- Copiar o artefato para o diretório de implantação do Tomcat.
- Reiniciar ou aguardar a implantação conforme o método escolhido.
- Registrar o caminho/context path.

## 8. Validação
- Verificar o estado dos serviços.
- Testar o Tomcat localmente.
- Testar o endereço publicado pelo Apache.
- Consultar logs em caso de falha.
- Salvar evidências em `../evidencias/`.

## 9. Registro obrigatório
Para cada procedimento, registrar:
- Objetivo.
- Pré-requisitos.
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
