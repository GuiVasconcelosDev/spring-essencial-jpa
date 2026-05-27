# Spring Essencial JPA

> Projeto didático para aprender Spring Boot, Spring Data JPA e desenvolvimento Web com Spring.

Este repositório é um exemplo prático que reúne persistência (JPA), camadas de serviço e controllers REST para estudar como o Spring Boot funciona na prática.

**Principais objetivos:**
- Aprender a configurar e usar Spring Data JPA.
- Criar endpoints Web com Spring MVC.
- Entender a estrutura básica de um projeto Spring Boot.

## Pré-requisitos
- JDK 21 instalado
- Maven (3.6+) instalado
- MySQL (ou um servidor compatível) disponível localmente ou via container

## Configuração padrão
As configurações de banco de dados estão em `src/main/resources/application.yaml`.

- URL padrão: `jdbc:mysql://localhost:3306/gym?createDatabaseIfNotExist=true`
- Usuário padrão: `root` (pode ser sobrescrito pela variável de ambiente `DATABASE_USERNAME`)
- Senha: vazia por padrão (use `DATABASE_PASSWORD` para sobrescrever)

Exemplo (variáveis de ambiente):

```bash
export DATABASE_USERNAME=myuser
export DATABASE_PASSWORD=mypassword
```

Com `spring.jpa.hibernate.ddl-auto: update` o esquema será atualizado automaticamente.

## Como executar

1. Buildar o projeto:

```bash
mvn clean package
```

2. Rodar pela Maven (modo desenvolvimento):

```bash
mvn spring-boot:run
```

3. Ou executar o JAR gerado:

```bash
java -jar target/spring-essencial-jpa-0.0.1-SNAPSHOT.jar
```

Por padrão a aplicação iniciará em `http://localhost:8080`.

## Testes

Executar testes unitários/integrados:

```bash
mvn test
```

## Documentação da API
O projeto inclui o Springdoc OpenAPI. A interface Swagger UI normalmente fica disponível em:

- `http://localhost:8080/swagger-ui.html` ou `http://localhost:8080/swagger-ui/index.html`

## Estrutura do código

- Aplicação principal: [src/main/java/br/com/vasconcelosdev/spring_essencial_jpa/SpringEssencialJpaApplication.java](src/main/java/br/com/vasconcelosdev/spring_essencial_jpa/SpringEssencialJpaApplication.java)
- Controllers REST: [src/main/java/br/com/vasconcelosdev/spring_essencial_jpa/controller](src/main/java/br/com/vasconcelosdev/spring_essencial_jpa/controller)
- Entidades JPA: [src/main/java/br/com/vasconcelosdev/spring_essencial_jpa/database/model](src/main/java/br/com/vasconcelosdev/spring_essencial_jpa/database/model)
- Repositórios: [src/main/java/br/com/vasconcelosdev/spring_essencial_jpa/database/repository](src/main/java/br/com/vasconcelosdev/spring_essencial_jpa/database/repository)

Explore as classes em `controller`, `service`, `database/model` e `database/repository` para entender o fluxo completo.

## Observações
- Projeto criado com finalidade educacional — ajustes de segurança, tratamento de dados sensíveis e configuração para produção não estão cobertos.
- Use um banco de dados de desenvolvimento (ou container) para experimentar; não use credenciais reais em ambiente de testes.