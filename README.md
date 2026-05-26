# Sistema de Controle de Cestas Básicas

Sistema web desenvolvido para auxiliar igrejas e ações sociais no controle de beneficiários e distribuição de cestas básicas.

---

## 📌 Objetivo

O projeto foi criado com o objetivo de organizar o cadastro de famílias beneficiadas e registrar as entregas realizadas, promovendo maior controle, transparência e eficiência nas ações sociais.

---

## 🚀 Tecnologias Utilizadas

- Java 21
- Spring Boot
- MySQL
- Thymeleaf
- Bootstrap 5
- Maven

---

## ⚙️ Funcionalidades

### 👥 Beneficiários
- Cadastro de beneficiários
- Edição de dados
- Exclusão com confirmação
- Validação de campos obrigatórios
- Listagem completa

### 📦 Entregas
- Registro de entregas
- Histórico de entregas
- Relacionamento entre beneficiário e entrega

---

## 🖥️ Telas do Sistema

### Tela Inicial


### Cadastro de Beneficiários


### Registro de Entregas


---

## 🗄️ Banco de Dados

O sistema utiliza MySQL para armazenamento das informações.

### Principais entidades:
- Beneficiário
- Entrega

---

## ▶️ Como Executar o Projeto

### Pré-requisitos

- Java 21
- MySQL
- Maven

---

### Configurar banco de dados

Crie um banco chamado:

```sql
controle_cestas
```

---

### Configurar application.properties

Exemplo:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/controle_cestas

spring.datasource.username=root

spring.datasource.password=1234

spring.jpa.hibernate.ddl-auto=update
```

---

### Executar projeto

Abra o projeto no IntelliJ IDEA e execute:

```java
ControleCestasApplication.java
```

O sistema ficará disponível em:

```text
http://localhost:8080
```

---

## 📚 Aprendizados

Durante o desenvolvimento deste projeto foram aplicados conceitos de:

- CRUD
- Programação orientada a objetos
- Persistência de dados
- Relacionamento entre entidades
- Desenvolvimento web com Spring Boot
- Integração com banco de dados MySQL

---

## 👨‍💻 Autor

Bruno Gabriel