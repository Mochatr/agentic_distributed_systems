# Agentic Distributed Systems

Coursework for a module on **distributed systems and agentic AI**: four hands-on activities and a
final project. They go from a single Spring Boot microservice to a full microservice architecture,
event-driven systems (CQRS / Event Sourcing, Kafka), and AI agents connected to microservices
through MCP.

## Contents

| Part | Topic | Status | Folder |
|---|---|---|---|
| **Activity 1** | Implementing a microservice | ✅ Done | [`activity-1/`](activity-1/) |
| **Activity 2** | Microservice architecture (Spring Cloud) + conversational AI agent | ✅ Done | [`activity-2/`](activity-2/) |
| **Activity 3** | Event-Driven Architecture: CQRS & Event Sourcing with Axon | ⏳ Not started | — |
| **Activity 4** | Event streaming with Kafka | ⏳ Not started | — |
| **Project** | Agentic distributed systems | ⏳ Not started | — |

Each part gets its own folder, with its own `README.md`, when work on it begins.

### Activity 1: Implementing a microservice
A bank-account microservice built in layers: JPA entity and Spring Data repository on H2, a REST API,
OpenAPI/Swagger documentation, Spring Data REST with projections, DTOs and mappers, a transactional
service layer, and a GraphQL API.

### Activity 2: Implementing a microservice architecture
An application that manages **invoices** containing **products** and belonging to **customers**:
- `customer-service` and `inventory-service`
- **Spring Cloud Gateway**, with static then dynamic routing
- **Eureka** discovery service
- `billing-service` calling the other services with **OpenFeign**
- **Spring Cloud Config** configuration service
- A **conversational AI agent** connected to the microservices via **MCP**, with **Discord** and
  **Telegram** clients
- An **Angular** front-end

### Activity 3: Event-Driven Architecture
**CQRS** and **Event Sourcing** with **Axon Framework** and **Axon Server**, for bank accounts:
create, activate, credit, debit, change status, statement history, and real-time tracking.
- **Command side:** commands, an aggregate holding the business rules, and events stored in an event store
- **Query side:** event handlers projecting into a PostgreSQL read model, served by query handlers
- **Real time:** Server-Sent Events with Project Reactor
- **Infrastructure:** PostgreSQL, PgAdmin and Axon Server with Docker Compose

### Activity 4: Kafka
- Run Kafka locally and with Docker; test it with the console producer and consumer
- With **Spring Cloud Stream**: a producer (via a REST controller), a consumer, and a supplier
- Real-time stream analytics with **Kafka Streams**, and a web page showing the results live

### Project: Agentic distributed systems
- **Part 1:** `customer-service` and `ebank-service` communicating with **OpenFeign**; fault tolerance with
  a **Resilience4j** circuit breaker; a gateway and a discovery service; tests with Postman and Swagger UI
- **Part 2:** an AI agent built with **Spring AI**; microservice features exposed via **MCP**; tests with an
  MCP client; chatbot clients over REST, Telegram and Discord
- **Part 3:** to be detailed

## Tech stack

| Area | Technologies |
|---|---|
| Language & build | Java 21, Maven |
| Framework | Spring Boot 3.5, Spring Data JPA, Spring Data REST, Spring for GraphQL, Spring Cloud 2025.0 |
| Microservices | Spring Cloud Gateway, Eureka, Config, OpenFeign, Resilience4j |
| Events & messaging | Axon Framework / Axon Server, Apache Kafka, Spring Cloud Stream, Kafka Streams |
| Data | H2, PostgreSQL |
| AI | Spring AI 1.1, MCP (Model Context Protocol) |
| Front-end & clients | Angular, Discord, Telegram |
| Tooling | Docker / Docker Compose, Swagger UI (springdoc), Postman / REST Client |

## Repository structure

```
.
├── .devcontainer/     # GitHub Codespaces environment (Java 21, Maven, Docker)
├── activity-1/        # Activity 1: bank-account microservice
├── activity-2/        # Activity 2: billing microservices, gateway, Eureka, config, AI agent (MCP), Angular
├── notes/             # Concept notes with diagrams
└── README.md
```

## Development environment

The repository is set up for **GitHub Codespaces**: opening it in a Codespace builds a container with
Java 21, Maven, Docker and Node.js, plus the VS Code extensions for Java, Spring Boot, REST Client, GraphQL and
Mermaid diagrams. Nothing needs to be installed locally.

To check the environment:

```bash
java -version && mvn -v && docker run --rm hello-world
```

## Secrets

API keys and bot tokens (`OPENAI_API_KEY`, `TELEGRAM_BOT_TOKEN`, `DISCORD_BOT_TOKEN`) are **never
committed**. They are provided through environment variables or Codespaces secrets.
