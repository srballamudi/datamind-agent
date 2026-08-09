# DataMind Agent - AI-Powered Database Query Agent

A Spring Boot application that uses LangChain4j and OpenAI's GPT models to intelligently query databases through natural language.

## Features

✨ **Natural Language Queries** - Ask questions in English, get database results  
🤖 **AI Agent** - Uses LangChain4j with tool-calling patterns  
💾 **Multi-Database Support** - H2 (dev), PostgreSQL (prod)  
🚀 **Production-Ready** - Spring Boot 3.3.4 with Java 17  
📊 **Sample Data** - Pre-loaded customers & orders for testing  

## Architecture

```
User Query
    ↓
REST API (/api/agent/query)
    ↓
DataAgent (LangChain4j)
    ↓
QueryTools (execute SQL, list tables, get schema)
    ↓
Database (H2/PostgreSQL)
    ↓
LLM Response (OpenAI GPT-4)
    ↓
User
```

## Prerequisites

- **Java 17+** (Amazon Corretto recommended)
- **Maven 3.9+**
- **OpenAI API Key** (optional - app runs without it, but agent won't work)

## Quick Start

### 1. Clone & Navigate
```bash
cd c:\Users\askmb\Downloads\spring-di-demo
```

### 2. Build
```bash
mvn clean install -DskipTests
```

### 3. Set OpenAI Key (Optional)
```powershell
$env:OPENAI_API_KEY = "sk-your-key-here"
```

### 4. Run
```bash
java -jar target/spring-di-demo-1.0.0.jar --server.port=8081
```

App starts at `http://localhost:8081`

### 5. Test the API

**PowerShell:**
```powershell
$response = Invoke-WebRequest -Uri "http://localhost:8081/api/agent/query" `
  -Method POST `
  -Body '{"question":"Show me all customers"}' `
  -Headers @{"Content-Type"="application/json"}
$response.Content | ConvertFrom-Json
```

**cURL (if available):**
```bash
curl -X POST http://localhost:8081/api/agent/query \
  -H "Content-Type: application/json" \
  -d '{"question":"Which customers spent over 1000?"}'
```

## Project Structure

```
spring-di-demo/
├── src/main/java/com/example/demo/
│   ├── DemoApplication.java          # Spring Boot entry point
│   └── agent/
│       ├── DataAgent.java            # AI Agent service
│       ├── DataQueryTool.java        # Query interface
│       ├── DataQueryToolImpl.java     # JDBC implementation
│       └── AgentController.java      # REST API
├── src/main/resources/
│   ├── application.yml               # Config
│   └── data.sql                      # Sample data
├── pom.xml                           # Maven config
└── target/                           # Build output
```

## Configuration

Edit `src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:h2:mem:testdb        # Change to PostgreSQL for production
    driver-class-name: org.h2.Driver
  
openai:
  api:
    key: ${OPENAI_API_KEY:your-key}  # Use environment variable
```

## Example Queries

The agent understands natural language:

- "Show me all customers"
- "Which orders were placed in January?"
- "Get customers with total_spent > 1500"
- "List the schema of the orders table"
- "How many customers are in the database?"

## API Endpoint

**POST** `/api/agent/query`

**Request:**
```json
{
  "question": "Show me all customers"
}
```

**Response (Success):**
```json
{
  "success": true,
  "response": "[{id=1, name=John Doe, ...}, ...]"
}
```

**Response (Error):**
```json
{
  "success": false,
  "response": "Error: Invalid API key"
}
```

## Development

### Rebuild after code changes
```bash
mvn clean install -DskipTests
```

### Run tests
```bash
mvn test
```

### View H2 Console
- URL: `http://localhost:8081/h2-console`
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: (empty)

## Database Setup

### H2 (Development)
Pre-loaded with sample data on startup via `data.sql`

### PostgreSQL (Production)
1. Update `application.yml` with PostgreSQL connection
2. Add PostgreSQL driver: Already in `pom.xml`
3. Create database and tables
4. Run with: `java -jar ... --spring.profiles.active=prod`

## Get an OpenAI API Key

1. Visit: https://platform.openai.com/account/api-keys
2. Sign up or log in
3. Create a new secret key
4. Set environment variable: `export OPENAI_API_KEY="sk-..."`
5. Restart the app

## Learning Resources

- **LangChain4j Docs:** https://docs.langchain4j.dev/
- **OpenAI API:** https://platform.openai.com/docs
- **Spring Boot Guides:** https://spring.io/guides
- **Coursera AI Agents:** https://www.coursera.org

## Project Phases

- ✅ Phase 1: Setup & Dependencies
- ✅ Phase 2: Local Testing
- 🔄 Phase 3: Database Adapter (PostgreSQL)
- ⏳ Phase 4: Memory & Conversation History
- ⏳ Phase 5: Production & Monitoring

## Troubleshooting

### Port 8081 already in use
```powershell
Get-NetTCPConnection -LocalPort 8081 | Stop-Process
# Or use different port:
java -jar target/spring-di-demo-1.0.0.jar --server.port=8082
```

### API returns 400 Bad Request
- Check that `OPENAI_API_KEY` is set to a valid key
- Without a valid key, the agent cannot call the LLM

### Database has no data
- Check that `data.sql` is in `src/main/resources/`
- Verify `spring.sql.init.mode: always` in `application.yml`
- Restart the app

## Contributing

1. Create feature branch: `git checkout -b feature/your-feature`
2. Make changes
3. Commit: `git commit -am "Add feature"`
4. Push: `git push origin feature/your-feature`
5. Open Pull Request

## License

MIT License - See LICENSE file

## Author

Created with ❤️ for learning Agentic AI + Spring Boot
