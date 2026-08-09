package com.example.demo.agent;

import dev.langchain4j.agent.tool.Tool;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.model.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

@Service
public class DataAgent {

    @Autowired
    private DataQueryTool queryTool;

    @Value("${openai.api.key:}")
    private String openaiKey;

    private DataAgentService agentService;

    public void init() {
        if (agentService == null && !openaiKey.isEmpty() && !openaiKey.equals("your-key-here")) {
            agentService = AiServices.builder(DataAgentService.class)
                    .chatLanguageModel(OpenAiChatModel.builder()
                            .apiKey(openaiKey)
                            .modelName("gpt-4")
                            .build())
                    .tools(new QueryTools(queryTool))
                    .build();
        }
    }

    public String askQuestion(String question) {
        if (openaiKey == null || openaiKey.isEmpty() || openaiKey.equals("your-key-here")) {
            return "Error: OpenAI API key not configured. Set OPENAI_API_KEY environment variable.";
        }
        init();
        return agentService.chat(question);
    }

    public interface DataAgentService {
        String chat(String userMessage);
    }

    public class QueryTools {
        private final DataQueryTool tool;

        public QueryTools(DataQueryTool tool) {
            this.tool = tool;
        }

        @Tool("Execute SQL query against database")
        public String executeSqlQuery(String sqlQuery) {
            try {
                List<Map<String, Object>> results = tool.executeQuery(sqlQuery);
                return results.isEmpty() ? "No results found" : results.toString();
            } catch (Exception e) {
                return "Error executing query: " + e.getMessage();
            }
        }

        @Tool("Get list of available database tables")
        public String listTables() {
            List<String> tables = tool.getAvailableTables();
            return "Available tables: " + String.join(", ", tables);
        }

        @Tool("Get schema for a specific table")
        public String getTableSchema(String tableName) {
            return tool.getTableSchema(tableName);
        }
    }
}
