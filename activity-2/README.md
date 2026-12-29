# Activity 2: Implementing a microservice architecture

An application that manages **invoices (bills)** containing **products** and belonging to **customers**,
built as a set of Spring Cloud microservices, then made **agentic** with an AI agent connected to the
services through MCP.

## Steps

| # | Task | Status |
|---|---|---|
| 1 | `customer-service`: manage customers | ✅ |
| 2 | `inventory-service`: manage products | ✅ |
| 3 | Spring Cloud Gateway | ✅ |
| 4 | Static routing configuration | ✅ |
| 5 | Eureka discovery service | ✅ |
| 6 | Dynamic gateway routes | ✅ |
| 7 | `billing-service` with OpenFeign | ✅ |
| 8 | Configuration service | ✅ |
| 9 | Conversational AI agent connected to the microservices via MCP | ⏳ |
| 10 | Discord and Telegram clients for the agent | ⏳ |
| 11 | Angular client | ⏳ |

## Services

| Service | Port | Purpose |
|---|---|---|
| `config-service` | 9999 | Spring Cloud Config, serving `config-repo/` |
| `discovery-service` | 8761 | Eureka registry (dashboard at `/`) |
| `customer-service` | 8081 | Customers (Spring Data REST at `/api/customers`) |
| `inventory-service` | 8082 | Products (Spring Data REST at `/api/products`) |
| `billing-service` | 8083 | Bills; enriched with customer and products via OpenFeign (`/api/bills/{id}`) |
| `gateway-service` | 8888 | Single entry point (Spring Cloud Gateway, reactive) |

## Run

Each service is a standalone Spring Boot app:

```bash
cd activity-2/customer-service && ./mvnw spring-boot:run
```
