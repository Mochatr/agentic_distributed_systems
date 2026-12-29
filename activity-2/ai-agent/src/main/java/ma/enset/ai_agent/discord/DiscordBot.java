package ma.enset.ai_agent.discord;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import ma.enset.ai_agent.agents.AIAgent;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.entities.channel.ChannelType;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.dv8tion.jda.api.requests.GatewayIntent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnExpression;
import org.springframework.stereotype.Component;

// Discord client of the agent. Answers direct messages, and channel messages that mention the bot.
// Enabled only when DISCORD_BOT_TOKEN is set. The "Message Content" intent must be enabled for the bot
// in the Discord developer portal.
@Component
@ConditionalOnExpression("!'${discord.bot.token:}'.isBlank()")
public class DiscordBot extends ListenerAdapter {

    private static final Logger log = LoggerFactory.getLogger(DiscordBot.class);
    private static final int MAX_MESSAGE_LENGTH = 2000;

    private final AIAgent aiAgent;
    private final String token;
    private JDA jda;

    public DiscordBot(AIAgent aiAgent, @Value("${discord.bot.token}") String token) {
        this.aiAgent = aiAgent;
        this.token = token;
    }

    // A bot that cannot connect (bad token, no network) is logged, but does not stop the agent's REST API
    @PostConstruct
    void start() {
        try {
            jda = JDABuilder.createLight(token,
                            GatewayIntent.GUILD_MESSAGES, GatewayIntent.DIRECT_MESSAGES, GatewayIntent.MESSAGE_CONTENT)
                    .addEventListeners(this)
                    .build();
            log.info("Discord bot started");
        } catch (Exception e) {
            log.error("Discord bot not started: {}", e.getMessage());
        }
    }

    @PreDestroy
    void stop() {
        if (jda != null) jda.shutdown();
    }

    @Override
    public void onMessageReceived(MessageReceivedEvent event) {
        if (event.getAuthor().isBot()) return;
        boolean direct = event.isFromType(ChannelType.PRIVATE);
        boolean mentioned = event.getMessage().getMentions().isMentioned(event.getJDA().getSelfUser());
        if (!direct && !mentioned) return;

        String question = event.getMessage().getContentDisplay()
                .replace("@" + event.getJDA().getSelfUser().getName(), "").trim();
        event.getChannel().sendTyping().queue();
        try {
            // One conversation memory per Discord channel
            String answer = aiAgent.ask("discord-" + event.getChannel().getId(), question);
            for (int i = 0; i < answer.length(); i += MAX_MESSAGE_LENGTH) {
                event.getChannel().sendMessage(answer.substring(i, Math.min(answer.length(), i + MAX_MESSAGE_LENGTH))).queue();
            }
        } catch (Exception e) {
            log.error("Discord message failed", e);
            event.getChannel().sendMessage("Sorry, I couldn't answer that.").queue();
        }
    }
}
