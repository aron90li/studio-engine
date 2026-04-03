package com.aron.studio.engine.data.datasource.tester;

import com.aron.studio.engine.data.datasource.DatasourceTester;
import org.apache.kafka.clients.admin.AdminClient;
import org.apache.kafka.clients.admin.DescribeClusterResult;
import org.springframework.stereotype.Component;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.util.Properties;
import java.util.concurrent.TimeUnit;

@Component
public class KafkaDatasourceTester implements DatasourceTester {
    @Override
    public boolean supports(String datasourceType) {
        return "Kafka".equalsIgnoreCase(datasourceType);
    }

    @Override
    public void testConnection(String linkJson) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode json = mapper.readTree(linkJson);

            Properties props = new Properties();
            props.put("bootstrap.servers", json.get("bootstrapServers").asText());

            String protocol = json.get("securityProtocol").asText();
            props.put("security.protocol", protocol);

            if (protocol.startsWith("SASL")) {
                JsonNode sasl = json.get("sasl");
                props.put("sasl.mechanism", sasl.get("mechanism").asText());
                String jaas = String.format(
                        "org.apache.kafka.common.security.scram.ScramLoginModule required username=\"%s\" password=\"%s\";",
                        sasl.get("username").asText(),
                        sasl.get("password").asText()
                );
                props.put("sasl.jaas.config", jaas);
            }

            if (protocol.contains("SSL")) {
                JsonNode ssl = json.get("ssl");
                if (ssl != null) {
                    props.put("ssl.truststore.location", ssl.get("trustStorePath").asText());
                    props.put("ssl.truststore.password", ssl.get("trustStorePassword").asText());
                }
            }

            try (AdminClient client = AdminClient.create(props)) {
                DescribeClusterResult result = client.describeCluster();

                // 触发真正网络调用
                result.nodes().get(5L, TimeUnit.SECONDS);
            }
        } catch (Exception e) {
            throw new RuntimeException("Kafka连接失败: " + e.getMessage(), e);
        }
    }

    public static void main(String[] args) {
        String linkJson = "{\"bootstrapServers\":\"localhost:9092\",\"securityProtocol\":\"SASL_PLAINTEXT\",\"sasl\":{\"mechanism\":\"SCRAM-SHA-512\",\"username\":\"admin\",\"password\":\"admin\"}}";

        new KafkaDatasourceTester().testConnection(linkJson);
        System.out.println("ok");
    }

}
