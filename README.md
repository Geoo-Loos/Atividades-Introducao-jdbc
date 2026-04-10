# 📚 Atividades: Introdução ao JDBC

Este repositório contém uma série de exercícios e implementações práticas para o aprendizado de **JDBC (Java Database Connectivity)**. O objetivo é consolidar o conhecimento sobre como aplicações Java se comunicam com bancos de dados relacionais.

## 📋 Conteúdo das Atividades

O projeto está dividido em etapas que demonstram o fluxo de evolução de uma aplicação JDBC:

* **Conexão Básica:** Configuração do `db.properties` e classe `DB` para gerenciar conexões.
* **Recuperação de Dados (R):** Uso de `Statement` e `ResultSet` para listar registros.
* **Inserção de Dados (C):** Uso de `PreparedStatement` e recuperação de IDs gerados com `RETURN_GENERATED_KEYS`.
* **Atualização de Dados (U):** Execução de comandos `UPDATE` (ex: reajuste salarial).
* **Remoção de Dados (D):** Implementação de `DELETE` com tratamento de exceções de integridade referencial.
* **Transações:** Controle de `commit` e `rollback` para garantir a consistência dos dados.

## 🛠️ Tecnologias e Ferramentas

* **Linguagem:** Java
* **Banco de Dados:** MySQL / MariaDB
* **Driver:** `mysql-connector-j`
* **IDE:** (Coloque aqui a que você usou, ex: Eclipse, VS Code ou IntelliJ)

## 🏗️ Estrutura de Pastas

* `src/application`: Contém as classes com o método `main` para testar cada funcionalidade.
* `src/db`: Classes utilitárias para conexão e fechamento de recursos.
* `src/model`: (Opcional) Classes de entidade e acesso a dados para o padrão DAO.
