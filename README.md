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
├── project-heatmap-ui/          # Web UI (port 8082)
├── project-stock-data/          # Core services + schedulers (port 8081)
├── project-data-provider/       # External API adapters (port 8080)
├── python/
│   ├── load_ohlcv_data.py
│   └── load_snp500_symbols.py
├── python_env_setup.sh         
├── requirements.txt            
├── docs/
│   ├── diagrams/
│   └── screenshots/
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

# Redis (replace with your own password)
docker run -d --name redis -p 6379:6379 \
  redis:7 --requirepass your_password_here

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
cd python

# 1. Create and activate the Python environment
chmod +x python_env_setup.sh
./python_env_setup.sh
source bootcamp-env/bin/activate

# 2. Install dependencies (if not already done by the script)
pip install -r requirements.txt

# 3. Run the notebooks in order
# - Import S&P 500 symbols into PostgreSQL
# - Fetch and store historical OHLC data
python load_snp500_symbols.py
python load_ohlcv_data.py
```

The `python_env_setup.sh` script will:
- Create a virtual environment named `bootcamp-env`
- Install required packages (`jupyterlab`, `numpy`, `pandas`, `sqlalchemy`, `psycopg2-binary`)
- Register the kernel for Jupyter

### Environment Variables

The application reads configuration from `src/main/resources/application.yml`.  
Secrets and environment-specific values are loaded from environment variables (sensitive keys have no defaults).

| Variable | Required | Description | Example / Default |
|----------|----------|-------------|-------------------|
| `SPRING_DATASOURCE_URL` | No | PostgreSQL JDBC URL | `jdbc:postgresql://localhost:5432/bootcamp_2604` |
| `SPRING_DATASOURCE_USERNAME` | No | Database username | `postgres` |
| `SPRING_DATASOURCE_PASSWORD` | No | Database password | `admin1234` |
| `SPRING_DATA_REDIS_HOST` | No | Redis host | `localhost` |
| `SPRING_DATA_REDIS_PORT` | No | Redis port | `6379` |
| `SPRING_DATA_REDIS_PASSWORD` | No | Redis password | `admin1234` |
| `DATA_PROVIDER_BASE_URL` | No | Base URL of the data-provider service | `http://localhost:8080/api/v1` |
| `OLLAMA_BASE_URL` | No | Ollama generate API endpoint | `http://localhost:11434/api/generate` |
| `OLLAMA_MODEL` | No | Ollama model name | `llama3.2` |
| `FINNHUB_API_KEY` | **Yes** | Finnhub API key | — |

#### Example (local)

```bash
export SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/bootcamp_2604
export SPRING_DATASOURCE_USERNAME=postgres
export SPRING_DATASOURCE_PASSWORD=admin1234
export SPRING_DATA_REDIS_HOST=localhost
export SPRING_DATA_REDIS_PORT=6379
export SPRING_DATA_REDIS_PASSWORD=admin1234
export FINNHUB_API_KEY=your_api_key_here

mvn spring-boot:run
```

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
