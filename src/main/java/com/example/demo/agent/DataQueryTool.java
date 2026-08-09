package com.example.demo.agent;

import java.util.List;
import java.util.Map;

public interface DataQueryTool {
    List<Map<String, Object>> executeQuery(String query);
    List<String> getAvailableTables();
    String getTableSchema(String tableName);
}
