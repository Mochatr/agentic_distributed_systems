package ma.enset.customer_service.mcp;

import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// Registers the @Tool methods with the MCP server (SSE endpoint: /sse)
@Configuration
public class McpServerConfig {

    @Bean
    ToolCallbackProvider customerToolCallbacks(CustomerTools customerTools) {
        return MethodToolCallbackProvider.builder().toolObjects(customerTools).build();
    }
}
