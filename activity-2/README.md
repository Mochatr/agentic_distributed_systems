# Activity 2: Implementing a microservice architecture

An application that manages **invoices (bills)** containing **products** and belonging to **customers**,
built as a set of Spring Cloud microservices, then made **agentic** with an AI agent connected to the
services through MCP, available from the web, Telegram and Discord.

## Steps

| # | Task | Where |
|---|---|---|
| 1 | `customer-service`: manage customers | [`customer-service/`](customer-service/) |
| 2 | `inventory-service`: manage products | [`inventory-service/`](inventory-service/) |
| 3 | Spring Cloud Gateway | [`gateway-service/`](gateway-service/) |
| 4 | Static routing configuration | [`gateway-service/…/application.yml`](gateway-service/src/main/resources/application.yml) |
| 5 | Eureka discovery service | [`discovery-service/`](discovery-service/) |
| 6 | Dynamic gateway routes | discovery locator + `lb://` routes in the gateway |
| 7 | `billing-service` with OpenFeign | [`billing-service/`](billing-service/) |
| 8 | Configuration service | [`config-service/`](config-service/), [`config-repo/`](config-repo/) |
| 9 | Conversational AI agent connected to the microservices via MCP | [`ai-agent/`](ai-agent/), `mcp/` package of each service |
| 10 | Discord and Telegram clients for the agent | `ai-agent/…/discord`, `ai-agent/…/telegram` |
| 11 | Angular client | [`angular-client/`](angular-client/) |

## Architecture

```mermaid
flowchart TB
    WEB[Angular client :4200] --> GW
    TG[Telegram] & DC[Discord] --> AG
    GW[gateway-service :8888] --> CS & IS & BS & AG
    AG[ai-agent :8087<br/>Spring AI + MCP client] -.MCP.-> CS & IS & BS
    BS[billing-service :8083] -->|OpenFeign| CS[customer-service :8081] & IS[inventory-service :8082]
    CS --> CDB[(H2)]
    IS --> IDB[(H2)]
    BS --> BDB[(H2)]
    CS & IS & BS & AG & GW -.register.-> DS[discovery-service :8761<br/>Eureka]
    CS & IS & BS & AG & GW -.config.-> CF[config-service :9999]
    CF --> REPO[/config-repo/]
```

## Services

| Service | Port | Purpose |
|---|---|---|
| `discovery-service` | 8761 | Eureka registry (dashboard at `/`) |
| `config-service` | 9999 | Spring Cloud Config, serving `config-repo/` (native backend) |
| `customer-service` | 8081 | Customers: Spring Data REST at `/api/customers`; MCP server at `/sse` |
| `inventory-service` | 8082 | Products: Spring Data REST at `/api/products`; MCP server at `/sse` |
| `billing-service` | 8083 | Bills enriched with customer and products via OpenFeign (`/api/bills`, `/api/bills/{id}`); MCP server at `/sse` |
| `gateway-service` | 8888 | Single entry point: `/api/customers`, `/api/products`, `/api/bills`, `/api/agent`, plus `/<service-name>/**` discovery routes |
| `ai-agent` | 8087 | Spring AI agent (OpenAI), MCP client of the three services: `POST /api/agent/chat`, `GET /api/agent/tools` |
| `angular-client` | 4200 | Web UI: products, customers, bills, chat with the agent |

Stack: Java 21, Spring Boot 3.5.16, Spring Cloud 2025.0.3, Spring AI 1.1.8, Angular 22.

## Run

Start the services in this order, each in its own terminal (`./mvnw spring-boot:run` in each folder):

1. `discovery-service`
2. `config-service`
3. `customer-service`, `inventory-service`
4. `billing-service` (creates sample bills from the customers and products above)
5. `ai-agent` (connects to the three MCP servers at startup)
6. `gateway-service`
7. `angular-client`: `npm install && npm start`

Then open port **4200** (Angular), **8888** (gateway) or **8761** (Eureka dashboard) from the Ports tab.

### Secrets (environment variables, never committed)

| Variable | Used by | Needed for |
|---|---|---|
| `OPENAI_API_KEY` | `ai-agent` | agent answers |
| `TELEGRAM_BOT_TOKEN` | `ai-agent` | Telegram bot (starts only if set) |
| `DISCORD_BOT_TOKEN` | `ai-agent` | Discord bot (starts only if set; enable the *Message Content* intent) |

In Codespaces, add them as **Codespaces secrets** (github.com → Settings → Codespaces → Secrets) so
they're available in every terminal.

## Try it

```bash
# Through the gateway
curl localhost:8888/api/customers
curl localhost:8888/api/bills/1

# The tools the agent discovered through MCP
curl localhost:8888/api/agent/tools

# Ask the agent (needs OPENAI_API_KEY)
curl -X POST localhost:8888/api/agent/chat -H 'Content-Type: application/json' \
     -d '{"conversationId":"demo","message":"Which products are low on stock?"}'

# Centralized configuration, refreshed without restart
curl localhost:8081/config-test
curl -X POST localhost:8081/actuator/refresh
```
