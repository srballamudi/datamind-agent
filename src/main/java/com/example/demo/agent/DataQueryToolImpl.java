package com.example.demo.agent;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Map;

@Component
public class DataQueryToolImpl implements DataQueryTool {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public List<Map<String, Object>> executeQuery(String query) {
        try {
            return jdbcTemplate.queryForList(query);
        } catch (Exception e) {
            throw new RuntimeException("Query execution failed: " + e.getMessage());
        }
    }

    @Override
    public List<String> getAvailableTables() {
        String query = "SELECT table_name FROM information_schema.tables WHERE table_schema = 'public'";
        List<Map<String, Object>> tables = jdbcTemplate.queryForList(query);
        return tables.stream()
                .map(t -> (String) t.get("table_name"))
                .toList();
    }

    @Override
    public String getTableSchema(String tableName) {
        String query = "SELECT column_name, data_type FROM information_schema.columns WHERE table_name = ?";
        List<Map<String, Object>> columns = jdbcTemplate.queryForList(query, tableName);
        
        StringBuilder schema = new StringBuilder();
        schema.append("Table: ").append(tableName).append("\n");
        for (Map<String, Object> col : columns) {
            schema.append("  - ").append(col.get("column_name"))
                    .append(" (").append(col.get("data_type")).append(")\n");
        }
        return schema.toString();
    }
}
