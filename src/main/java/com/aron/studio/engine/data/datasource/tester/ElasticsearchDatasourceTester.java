package com.aron.studio.engine.data.datasource.tester;

import com.aron.studio.engine.data.datasource.DatasourceTester;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.client.CredentialsProvider;
import org.apache.http.impl.client.BasicCredentialsProvider;
import org.elasticsearch.client.Request;
import org.elasticsearch.client.Response;
import org.elasticsearch.client.RestClient;
import org.elasticsearch.client.RestClientBuilder;
import org.springframework.stereotype.Component;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.Arrays;

@Component
public class ElasticsearchDatasourceTester implements DatasourceTester {

    private static final int TIMEOUT = 5;

    @Override
    public boolean supports(String datasourceType) {
        return "Elasticsearch".equalsIgnoreCase(datasourceType)
                || "ES".equalsIgnoreCase(datasourceType);
    }

    @Override
    public void testConnection(String linkJson) {
        RestClient restClient = null;

        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode json = mapper.readTree(linkJson);

            String hostsStr = json.get("hosts").asText();
            String[] hosts = hostsStr.split(",");

            HttpHost[] httpHosts = Arrays.stream(hosts)
                    .map(String::trim)
                    .map(HttpHost::create)
                    .toArray(HttpHost[]::new);

            RestClientBuilder builder = RestClient.builder(httpHosts);

            // ======================
            // 认证配置
            // ======================
            builder.setHttpClientConfigCallback(httpClientBuilder -> {

                // Basic 认证
                if (json.has("username") && json.has("password")) {
                    String username = json.get("username").asText();
                    String password = json.get("password").asText();

                    if (!username.isEmpty()) {
                        CredentialsProvider provider = new BasicCredentialsProvider();
                        provider.setCredentials(AuthScope.ANY,
                                new UsernamePasswordCredentials(username, password));

                        httpClientBuilder.setDefaultCredentialsProvider(provider);
                    }
                }

                // API Key 认证
                if (json.has("apiKey")) {
                    String apiKey = json.get("apiKey").asText();
                    if (!apiKey.isEmpty()) {
                        httpClientBuilder.addInterceptorLast((HttpRequestInterceptor) (request, context) -> {
                            request.addHeader("Authorization", "ApiKey " + apiKey);
                        });
                    }
                }

                return httpClientBuilder;
            });

            // ======================
            // 超时配置（很重要）
            // ======================
            builder.setRequestConfigCallback(requestConfigBuilder ->
                    requestConfigBuilder
                            .setConnectTimeout(TIMEOUT * 1000)
                            .setSocketTimeout(TIMEOUT * 1000)
            );

            restClient = builder.build();

            // ======================
            // 核心测试（推荐接口）
            // ======================
            Request request = new Request("GET", "/");
            Response response = restClient.performRequest(request);

            int statusCode = response.getStatusLine().getStatusCode();

            if (statusCode != 200) {
                throw new RuntimeException("ES连接失败，状态码: " + statusCode);
            }

        } catch (Exception e) {

            // ======================
            // 错误分类（非常关键）
            // ======================
            String msg = e.getMessage();

            if (msg != null) {
                if (msg.contains("Connection refused") || msg.contains("connect timed out")) {
                    throw new RuntimeException("ES连接失败: 网络不可达", e);
                }
                if (msg.contains("401")) {
                    throw new RuntimeException("ES连接失败: 认证失败（用户名密码/API Key错误）", e);
                }
                if (msg.contains("403")) {
                    throw new RuntimeException("ES连接失败: 无权限访问", e);
                }
            }

            throw new RuntimeException("ES连接失败: " + e.getMessage(), e);

        } finally {
            if (restClient != null) {
                try {
                    restClient.close();
                } catch (IOException ignored) {
                }
            }
        }
    }

}
