package ma.enset.ai_agent.web;

import ma.enset.ai_agent.agents.AIAgent;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/agent")
public class AIAgentController {

    private final AIAgent aiAgent;

    public AIAgentController(AIAgent aiAgent) {
        this.aiAgent = aiAgent;
    }

    public record ChatRequest(String conversationId, String message) { }

    public record ChatResponse(String conversationId, String answer) { }

    // POST /api/agent/chat  {"conversationId": "abc", "message": "Which products are low on stock?"}
    @PostMapping("/chat")
    public ChatResponse chat(@RequestBody ChatRequest request) {
        String conversationId = request.conversationId() == null ? "default" : request.conversationId();
        return new ChatResponse(conversationId, aiAgent.ask(conversationId, request.message()));
    }

    // The tools the agent discovered from the MCP servers
    @GetMapping("/tools")
    public List<String> tools() {
        return aiAgent.toolNames();
    }
}
