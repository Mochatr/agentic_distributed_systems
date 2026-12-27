# Activity 1: Implementing a microservice

A microservice that manages **bank accounts** (`Compte`), built step by step with Spring Boot and
organised in layers: data, business and web.

## Objective

Build one microservice the professional way, as the unit that later activities combine into a
distributed system:
- persist data with JPA and Spring Data;
- expose it through REST, Spring Data REST and GraphQL;
- document the API with OpenAPI / Swagger;
- separate the API model from the database model with DTOs and mappers;
- keep business rules in a transactional service layer.

## Steps

| # | Task | Implementation |
|---|---|---|
| 1 | Spring Boot project with Web, Spring Data JPA, H2, Lombok | [`pom.xml`](bank-account-service/pom.xml) |
| 2 | `Compte` JPA entity | [`entities/Compte`](bank-account-service/src/main/java/ma/enset/bank_account_service/entities/Compte.java), [`enums/AccountType`](bank-account-service/src/main/java/ma/enset/bank_account_service/enums/AccountType.java) |
| 3 | `CompteRepository` based on Spring Data | [`repositories/CompteRepository`](bank-account-service/src/main/java/ma/enset/bank_account_service/repositories/CompteRepository.java) |
| 4 | Test the DAO layer | `CommandLineRunner` in [`BankAccountServiceApplication`](bank-account-service/src/main/java/ma/enset/bank_account_service/BankAccountServiceApplication.java), [`CompteRepositoryTest`](bank-account-service/src/test/java/ma/enset/bank_account_service/repositories/CompteRepositoryTest.java) |
| 5 | RESTful web service | [`web/CompteRestController`](bank-account-service/src/main/java/ma/enset/bank_account_service/web/CompteRestController.java) |
| 6 | Test with a REST client | [`requests.http`](bank-account-service/requests.http) |
| 7 | Swagger documentation (`springdoc-openapi-starter-webmvc-ui` 2.8.13) | [`pom.xml`](bank-account-service/pom.xml) |
| 8 | Spring Data REST with projections | `@RepositoryRestResource` on the repository, [`entities/CompteSummary`](bank-account-service/src/main/java/ma/enset/bank_account_service/entities/CompteSummary.java) |
| 9 | DTOs and mappers | [`dtos/`](bank-account-service/src/main/java/ma/enset/bank_account_service/dtos/), [`mappers/CompteMapper`](bank-account-service/src/main/java/ma/enset/bank_account_service/mappers/CompteMapper.java) |
| 10 | Service (business) layer | [`services/`](bank-account-service/src/main/java/ma/enset/bank_account_service/services/), [`exceptions/`](bank-account-service/src/main/java/ma/enset/bank_account_service/exceptions/), [`web/RestExceptionHandler`](bank-account-service/src/main/java/ma/enset/bank_account_service/web/RestExceptionHandler.java) |
| 11 | GraphQL web service | [`graphql/schema.graphqls`](bank-account-service/src/main/resources/graphql/schema.graphqls), [`web/CompteGraphQLController`](bank-account-service/src/main/java/ma/enset/bank_account_service/web/CompteGraphQLController.java) |

## Architecture

```mermaid
flowchart LR
    C[REST / GraphQL client] --> RC[CompteRestController]
    C --> GC[CompteGraphQLController]
    C --> DR[Spring Data REST]
    RC & GC -->|DTOs| S[CompteService]
    S --> M[CompteMapper]
    S -->|Entity| R[CompteRepository]
    DR --> R
    R --> DB[(H2)]
```

## Tech stack

Java 21, Spring Boot **3.5.16** (chosen because springdoc 2.8.13 targets Boot 3.5), Spring Web,
Spring Data JPA, Spring Data REST, Spring for GraphQL, H2, Lombok, ModelMapper, springdoc-openapi.

## Run

```bash
cd activity-1/bank-account-service
./mvnw spring-boot:run
```

The service starts on port **8081** and inserts 10 sample accounts.

| URL | What |
|---|---|
| `/api/comptes` | REST API (GET, POST, PUT, DELETE) |
| `/swagger-ui.html` | Swagger UI |
| `/v3/api-docs` | OpenAPI description |
| `/comptes` | Spring Data REST (HAL, paging, sorting) |
| `/comptes?projection=summary` | Projection: `id`, `balance`, `type` |
| `/comptes/search/byType?type=SAVING_ACCOUNT` | Derived query |
| `/graphiql` | GraphQL playground (endpoint: `/graphql`) |
| `/h2-console` | H2 console: JDBC URL `jdbc:h2:mem:bank-db`, user `sa`, empty password |

In Codespaces, open port 8081 from the **Ports** tab and append the path.

## Examples

REST:

```http
POST /api/comptes
Content-Type: application/json

{ "balance": 2500, "currency": "MAD", "type": "CURRENT_ACCOUNT" }
```

GraphQL:

```graphql
query { comptes { id balance type } }

mutation { addCompte(compte: { balance: 700, currency: "MAD", type: SAVING_ACCOUNT }) { id createdAt } }
```

## Tests

```bash
./mvnw test
```

7 tests: application context, repository (`@DataJpaTest`), mapper, and service (Mockito).
