package com.aron.studio.engine.data.datasource.tester;

import com.aron.studio.engine.data.datasource.DatasourceTester;
import org.springframework.stereotype.Component;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.sql.Connection;
import java.sql.DriverManager;

@Component
public class MySQLDatasourceTester implements DatasourceTester {
    @Override
    public boolean supports(String datasourceType) {
        return "MySQL".equalsIgnoreCase(datasourceType);
    }

    @Override
    public void testConnection(String linkJson) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode json = mapper.readTree(linkJson);

            String url = json.get("jdbcUrl").asText();
            String username = json.get("username").asText();
            String password = json.get("password").asText();

            try (Connection conn = DriverManager.getConnection(url, username, password)) {
                if (!conn.isValid(5)) {
                    throw new RuntimeException("连接无效");
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("MySQL连接失败: " + e.getMessage(), e);
        }
    }

}
