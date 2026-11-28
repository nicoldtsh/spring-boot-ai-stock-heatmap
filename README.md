# AI-Powered S&P 500 Market Heatmap with Spring Boot & Ollama

A modular Spring Boot platform that delivers a real-time S&P 500 heatmap, interactive candlestick charts, company profiles, and LLM-powered news sentiment analysis.

![Heatmap](docs/screenshots/heatmap.png)
![Candlestick](docs/screenshots/candlestick.png)

## Features

- Real-time S&P 500 heatmap (auto-refreshes every 10 seconds)
- Interactive candlestick charts with historical OHLC data
- Company profiles (logo, market cap, industry, exchange, etc.)
- AI news sentiment analysis powered by Ollama (`llama3.2`)
- Continuous quote refresh + scheduled profile & OHLC updates
- Admin endpoints for manual refresh

## Architecture

### System Overview

![System Overview](docs/diagrams/system-overview.png)

**Modules**
- `project-heatmap-ui` (port 8082) — Web UI + JSON API for heatmap and candlestick
- `project-stock-data` (port 8081) — Query services, schedulers, Redis cache, PostgreSQL persistence
- `project-data-provider` (port 8080) — Adapters for Finnhub and Yahoo Finance

**External systems**: PostgreSQL · Redis · Finnhub · Yahoo Finance · Ollama

### Data Collection Flow

![Data Collection Flow](docs/diagrams/data-collection-flow.png)

### Detailed Backend Components

![Detailed Components](docs/diagrams/component-diagram-detail.png)

### Entity Relationship Diagram

![ER Diagram](docs/diagrams/er-diagram.png)

- `stocks` 1 — 1 `stock_profiles`
- `stocks` 1 — * `stock_ohlc_data`

Redis is used purely as a cache (quotes and profiles).

## Tech Stack

- **Language**: Java 21
- **Framework**: Spring Boot
- **Persistence**: Spring Data JPA + PostgreSQL
- **Cache**: Redis
- **AI**: Ollama (`llama3.2`)
- **External APIs**: Finnhub, Yahoo Finance
- **Seed Data**: Python notebooks (SQLAlchemy)

## Project Structure

```text
├── project-heatmap-ui/          # Web UI
├── project-stock-data/          # Core services + schedulers
├── project-data-provider/       # External API adapters
├── python-seed/                 # Offline S&P 500 import
│   ├── requirements.txt
│   ├── python_env_setup.sh
│   └── notebooks/
├── docs/
│   ├── diagrams/
│   └── screenshots/
├── docker-compose.yml
└── README.md
```

## Getting Started

### Prerequisites

- Java 21
- PostgreSQL 14+
- Redis 6+
- Ollama with the `llama3.2` model pulled
- A free Finnhub API key → [Sign up here](https://finnhub.io)

### Setup

```bash
git clone <your-repo>
cd <repo-name>

# Start infrastructure
docker-compose up -d postgres redis

# Pull Ollama model (if not already present)
ollama pull llama3.2

# Set your Finnhub API key
export FINNHUB_API_KEY=your_api_key_here

# Start services (order matters)
cd project-data-provider && ./mvnw spring-boot:run
cd ../project-stock-data && ./mvnw spring-boot:run
cd ../project-heatmap-ui && ./mvnw spring-boot:run
```

Open [http://localhost:8082](http://localhost:8082)

### Seed Initial Data (S&P 500 + Historical OHLC)

```bash
cd python-seed

# 1. Create and activate the Python environment
chmod +x python_env_setup.sh
./python_env_setup.sh
source bootcamp-env/bin/activate

# 2. Install dependencies (if not already done by the script)
pip install -r requirements.txt

# 3. Run the notebooks in order
# - Import S&P 500 symbols into PostgreSQL
# - Fetch and store historical OHLC data
jupyter lab
```

The `python_env_setup.sh` script will:
- Create a virtual environment named `bootcamp-env`
- Install required packages (`jupyterlab`, `numpy`, `pandas`, `sqlalchemy`, `psycopg2-binary`)
- Register the kernel for Jupyter

### Environment Variables

```bash
FINNHUB_API_KEY=your_api_key_here
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/stockdb
SPRING_DATASOURCE_USERNAME=postgres
SPRING_DATASOURCE_PASSWORD=postgres
SPRING_DATA_REDIS_HOST=localhost
OLLAMA_BASE_URL=http://localhost:11434
```

See `.env.example` in each module for the full list.

## Key Endpoints

| Service          | Port | Main Routes                                      |
|------------------|------|--------------------------------------------------|
| Heatmap UI       | 8082 | `/`, `/api/heatmap`, `/candlestick/{symbol}`     |
| Stock Data       | 8081 | Heatmap, OHLC, News + Admin refresh endpoints    |
| Data Provider    | 8080 | `/api/v1/{quote,profile,news,ohlc}/{symbol}`     |

## Development Notes

- Quote refresh runs continuously (one symbol per second) and is paused during profile refresh via `SchedulerControl`.
- OHLC updates are incremental (starts two days before the last stored date).
- Profile cache miss returns `null` (heatmap reads Redis only).
- News analysis degrades gracefully when Finnhub or Ollama is unavailable.

## License

MIT
