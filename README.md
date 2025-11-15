# API de Controle Financeiro Pessoal 💸

![Status](https://img.shields.io/badge/Status-Em%20Desenvolvimento-green?style=for-the-badge)
![Java](https://img.shields.io/badge/Java-17%2B-orange?style=for-the-badge&logo=java)
![Spring](https://img.shields.io/badge/Spring%20Boot-3.x-blue?style=for-the-badge&logo=spring)

API REST para um sistema de controle financeiro pessoal. Este projeto foi desenvolvido como parte do meu portfólio de desenvolvedor Java, com o objetivo de demonstrar habilidades em construção de APIs, persistência de dados e boas práticas de desenvolvimento backend.

---

## 🚀 Tecnologias Utilizadas

Este projeto foi construído utilizando as seguintes tecnologias:

* **Java 17+**
* **Spring Boot 3** (incluindo Spring Web e Spring Boot DevTools)
* **Spring Data JPA** (para persistência de dados)
* **PostgreSQL** (Banco de dados relacional)
* **Maven** (Gerenciador de dependências)
* **Lombok** (Para redução de código boilerplate)

---

## 📋 Funcionalidades Principais

O projeto implementa um CRUD (Create, Read, Update, Delete) completo para o gerenciamento de lançamentos financeiros.

-   [x] **Criar** um novo lançamento (Receita ou Despesa)
-   [x] **Listar** todos os lançamentos
-   [x] **Buscar** um lançamento por ID
-   [x] **Atualizar** um lançamento existente
-   [x] **Deletar** um lançamento

---

## ⚙️ Como Executar o Projeto

Para executar este projeto localmente, siga os passos abaixo:

### Pré-requisitos

* JDK 17 ou superior
* Apache Maven 3.8+
* PostgreSQL (ou Docker para rodar uma instância)
* Um cliente de API (como [Postman](https://www.postman.com/) ou [Insomnia](https://insomnia.rest/))

### 1. Clone o Repositório
```bash
git clone https://github.com/LucasMs2/projeto-controle-financeiro

```

```bash
cd projeto-controle-financeiro
```

### 2. Configure o Banco de Dados (PostgreSQL)
Este projeto espera um banco de dados PostgreSQL rodando em localhost:5432 com o nome controledb.

Opção rápida com Docker: execute o comando abaixo no seu terminal para subir um container já configurado:
```bash
docker run --name postgre-financeiro -e POSTGRES_USER=admin -e POSTGGRES_PASSWORD=admin -e POSTGRES_DB=controledb -p 5432:5432 -d postgres
```

### 3. Configure o application.properties
Verifique se o seu arquivo src/main/resources/application.properties está com as credenciais corretas:
* spring.datasource.url=jdbc:postgresql://localhost:5432/controledb;
* spring.datasource.username=admin;
* spring.datasource.password=admin;
* spring.jpa.hibernate.ddl-auto=update;
* spring.jpa.show-sql=true;
### 4. Execute a Aplicação
```bash
mvn spring-boot:run
```
A API estará disponível em ```http://localhost:8080```
