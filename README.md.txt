# 👥 Gerenciador de Clientes

Sistema completo de gestão e cadastro de clientes desenvolvido em Java Web. O projeto adota o padrão de arquitetura **DAO (Data Access Object)** para persistência de dados e utiliza uma interface responsiva baseada em componentes nativos modernos (HTML5/CSS3/JavaScript).

## 🚀 Tecnologias Utilizadas

- **Front-end:** HTML5, CSS3 (Google Fonts Inter), JavaScript nativo (Fetch API / Async-Await)
- **Back-end:** Java Core, Java Servlets (Java EE / Jakarta EE)
- **Banco de Dados:** MySQL 8.0
- **Servidor de Aplicação:** Apache Tomcat

## 📦 Funcionalidades

- [x] Cadastro completo de clientes com validação e máscaras nativas (CPF, Telefone, etc.).
- [x] Listagem dinâmica consumindo API local por meio de JSON.
- [x] Consulta individualizada por ID com renderização de perfil de usuário.
- [x] Atualização cadastral inteligente com pré-preenchimento automático.
- [x] Remoção lógica e física de registros com confirmação de segurança.

## 🛠️ Como Executar o Projeto

### 1. Pré-requisitos
- JDK 8 ou superior instalado.
- Apache Tomcat configurado na sua IDE (NetBeans/Eclipse/VS Code).
- Servidor MySQL ativo.

### 2. Configuração do Banco de Dados
Instancie o banco de dados executando o seguinte script no seu terminal MySQL ou Workbench:

```sql
CREATE DATABASE BdGerenciador;
USE BdGerenciador;

CREATE TABLE cliente (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    cpf VARCHAR(14) NOT NULL UNIQUE,
    email VARCHAR(100),
    tel VARCHAR(20),
    ende VARCHAR(255),
    dtnasc DATE NOT NULL,
    status VARCHAR(10) DEFAULT 'Ativo',
    sexo VARCHAR(25),
    estcivil VARCHAR(30)
);