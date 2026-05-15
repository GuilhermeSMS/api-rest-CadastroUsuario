# 👥 API REST - Cadastro de Usuário

Uma API RESTful completa desenvolvida em Java e Spring Boot para o gerenciamento de cadastros de usuários. Este projeto demonstra a estruturação de uma API moderna utilizando o padrão de camadas, persistência de dados com PostgreSQL e documentação automatizada.

---

## 🚀 Tecnologias e Documentações Oficiais

Abaixo estão as principais tecnologias utilizadas no projeto, com links para suas respectivas documentações oficiais para consulta:

* **[Java (JDK 17+)](https://docs.oracle.com/en/java/)**: Linguagem de programação.
* **[Spring Boot 3](https://spring.io/projects/spring-boot)**: Framework principal para a criação da API.
* **[Spring Data JPA](https://spring.io/projects/spring-data-jpa) / [Hibernate](https://hibernate.org/orm/)**: Mapeamento Objeto-Relacional (ORM) e persistência de dados.
* **[PostgreSQL](https://www.postgresql.org/docs/)**: Banco de dados relacional.
* **[Springdoc OpenAPI (Swagger)](https://springdoc.org/)**: Geração automática da documentação interativa da API.
* **[Maven](https://maven.apache.org/guides/index.html)**: Gerenciador de dependências e build.

---

## ⚙️ Pré-requisitos

Antes de baixar e rodar o projeto, você precisa ter instalado em sua máquina:
1. **[Git](https://git-scm.com/downloads)**
2. **[Java JDK 17](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html)** (ou superior)
3. **[PostgreSQL](https://www.postgresql.org/download/)** e uma ferramenta gráfica como o **[pgAdmin](https://www.pgadmin.org/)**.
4. Uma IDE de sua preferência (recomendado: **[IntelliJ IDEA](https://www.jetbrains.com/idea/download/)**).

---

## 🗄️ Passo a Passo: Configuração do Banco de Dados

### 1. Criando o banco no PostgreSQL
1. Abra o seu `pgAdmin` ou terminal do Postgres.
2. Conecte-se ao servidor local.
3. Crie um banco de dados com o nome exato de: `cadastro_usuario`.

### 2. Configurando o projeto para se conectar ao banco
No seu projeto, navegue até a pasta `src/main/resources/` e abra o arquivo `application.properties`.
Cole as configurações abaixo (substitua `SUA_SENHA_AQUI` pela senha real do seu banco local):

```properties
# CONFIGURAÇÕES DO POSTGRESQL
spring.application.name=api-rest-CadastroUsuario
spring.datasource.url=jdbc:postgresql://localhost:5432/cadastro_usuario
spring.datasource.username=postgres
spring.datasource.password=SUA_SENHA_AQUI
spring.datasource.driver-class-name=org.postgresql.Driver

# CONFIGURAÇÕES DO JPA / HIBERNATE
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect

# CONFIGURAÇÕES DO SWAGGER / OPENAPI
springdoc.swagger-ui.path=/swagger-ui.html
springdoc.api-docs.path=/v3/api-docs
springdoc.swagger-ui.operationsSorter=method
```

---

## 🖥️ Passo a Passo: Rodando a Aplicação

### 1. Clone o repositório
Abra o seu terminal e rode o comando abaixo:

```bash
git clone https://github.com/SEU_USUARIO/api-rest-CadastroUsuario.git
cd api-rest-CadastroUsuario
```

### 2. Execute o projeto
Você pode rodar pelo botão "Play" da sua IDE na classe `ApiRestCadastroUsuarioApplication`, ou pelo terminal:

**No Windows:**
```bash
.\mvnw spring-boot:run
```

**No Mac/Linux:**
```bash
./mvnw spring-boot:run
```

A API vai iniciar na porta `8080` e as tabelas serão criadas automaticamente no banco.

---

## 📖 Como testar a API

Você tem duas formas principais de testar as rotas (Endpoints) da API:

### Opção 1: Via Swagger (Recomendado e mais fácil)
Com o projeto rodando, o Swagger gera uma interface gráfica interativa.
Abra o seu navegador e acesse: 👉 **[http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)**
Lá você encontrará os métodos `POST` e `GET`. Basta clicar em **"Try it out"**, preencher os dados e executar!

### Opção 2: Via Postman / Insomnia
Se preferir usar um software de testes de API, aqui estão exemplos de requisições:

**1. Cadastrar um Usuário (POST)**
* **URL:** `http://localhost:8080/usuarios`
* **Método:** `POST`
* **Body (JSON):**

```json
{
  "nome": "Guilherme Muniz",
  "email": "guilherme@email.com",
  "senha": "senhaSegura123"
}
```

**2. Listar Usuários (GET)**
* **URL:** `http://localhost:8080/usuarios`
* **Método:** `GET`

---

## 📁 Estrutura de Pastas do Projeto

O projeto segue a arquitetura de camadas:
* `controller`: Recebe as requisições HTTP da internet e devolve as respostas.
* `dto` (Data Transfer Object): Objetos usados para transportar dados (segurança e simplificação).
* `model`: Classes que representam as tabelas no banco de dados (`@Entity`).
* `repository`: Interfaces do Spring Data JPA que conversam diretamente com o banco.
* `service`: Onde ficam as regras de negócio do sistema.
* `config`: Classes de configurações gerais (como o Swagger).

---
Desenvolvido por **Guilherme Muniz**