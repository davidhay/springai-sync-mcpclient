package com.ealanta.mcpclient;

import io.modelcontextprotocol.client.transport.HttpClientStreamableHttpTransport;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import io.modelcontextprotocol.client.McpClient;
import io.modelcontextprotocol.client.McpSyncClient;
import io.modelcontextprotocol.spec.McpSchema;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class McpClientTest {

    private McpSyncClient mcpClient;

    @BeforeEach
    void setup() {
        var transport = HttpClientStreamableHttpTransport.builder("http://localhost:8080/mcp").build();
        mcpClient = McpClient.sync(transport)
                .requestTimeout(Duration.ofSeconds(10))
//                    .capabilities(McpSchema.ClientCapabilities.builder()
//                            .roots(true)      // Enable roots capability
//                            //.sampling()       // Enable sampling capability
//                            //.elicitation()    // Enable elicitation capability
//                            .build()); 
                //sampling(request -> CreateMessageResult.builder()...build())
                //.elicitation(elicitRequest -> ElicitResult.builder()...build())
                //.toolsChangeConsumer((List<McpSchema.Tool> tools) -> ...)
                //.resourcesChangeConsumer((List<McpSchema.Resource> resources) -> ...)
                //.promptsChangeConsumer((List<McpSchema.Prompt> prompts) -> ...)
                //.loggingConsumer((LoggingMessageNotification logging) -> ...)
                //.progressConsumer((ProgressNotification progress) -> ...)
                .build();
    }

    @Test
    void listWeatherTools() {
        
        mcpClient.initialize();
        
        // 1. Use the McpClient to list the tools
        List<McpSchema.Tool> tools = mcpClient.listTools().tools();

        // 2. Extract the tool names
        List<String> toolNames = tools.stream()
                .map(McpSchema.Tool::name)
                .toList();

        // 3. Assert that the two tools from WeatherService are present
        assertTrue(toolNames.contains("getWeatherForecastByLocation"), "Tool 'getWeatherForecastByLocation' should be present");
        assertTrue(toolNames.contains("getAlerts"), "Tool 'getAlerts' should be present");
    }
}
