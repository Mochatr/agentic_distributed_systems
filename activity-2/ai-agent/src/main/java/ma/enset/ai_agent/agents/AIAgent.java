package ma.enset.ai_agent.agents;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

// The agent: an LLM (ChatClient) + the tools of the microservices (discovered through MCP) + a memory per conversation
@Service
public class AIAgent {

    private static final String SYSTEM_PROMPT = """
            You are the assistant of a billing application made of microservices.
            Use the available tools to answer questions about customers, products and bills.
            Never invent data: if the tools do not return it, say that you don't know.
            Answer in the language of the user, concisely.
            """;

    private final ChatClient chatClient;
    private final List<ToolCallback> tools;

    // The MCP client auto-configuration provides one ToolCallbackProvider wrapping the tools of every connected
    // MCP server. A List keeps the agent usable (without tools) when no MCP server is configured.
    public AIAgent(ChatClient.Builder chatClientBuilder, List<ToolCallbackProvider> toolCallbackProviders) {
        this.tools = toolCallbackProviders.stream()
                .flatMap(provider -> Arrays.stream(provider.getToolCallbacks()))
                .toList();
        ChatMemory chatMemory = MessageWindowChatMemory.builder().maxMessages(20).build();
        this.chatClient = chatClientBuilder
                .defaultSystem(SYSTEM_PROMPT)
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                .defaultToolCallbacks(tools)
                .build();
    }

    public String ask(String conversationId, String question) {
        return chatClient.prompt()
                .user(question)
                .advisors(advisor -> advisor.param(ChatMemory.CONVERSATION_ID, conversationId))
                .call()
                .content();
    }

    public List<String> toolNames() {
        return tools.stream().map(tool -> tool.getToolDefinition().name()).toList();
    }
}
