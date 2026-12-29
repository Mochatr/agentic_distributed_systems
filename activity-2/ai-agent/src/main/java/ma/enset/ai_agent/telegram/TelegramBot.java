package ma.enset.ai_agent.telegram;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import ma.enset.ai_agent.agents.AIAgent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnExpression;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.longpolling.TelegramBotsLongPollingApplication;
import org.telegram.telegrambots.longpolling.util.LongPollingSingleThreadUpdateConsumer;
import org.telegram.telegrambots.meta.api.methods.ActionType;
import org.telegram.telegrambots.meta.api.methods.send.SendChatAction;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;

// Telegram client of the agent (long polling: no public URL needed). Enabled only when TELEGRAM_BOT_TOKEN is set.
@Component
@ConditionalOnExpression("!'${telegram.bot.token:}'.isBlank()")
public class TelegramBot implements LongPollingSingleThreadUpdateConsumer {

    private static final Logger log = LoggerFactory.getLogger(TelegramBot.class);
    private static final int MAX_MESSAGE_LENGTH = 4096;

    private final AIAgent aiAgent;
    private final String token;
    private final TelegramClient telegramClient;
    private TelegramBotsLongPollingApplication botsApplication;

    public TelegramBot(AIAgent aiAgent, @Value("${telegram.bot.token}") String token) {
        this.aiAgent = aiAgent;
        this.token = token;
        this.telegramClient = new OkHttpTelegramClient(token);
    }

    // A bot that cannot connect (bad token, no network) is logged, but does not stop the agent's REST API
    @PostConstruct
    void start() {
        try {
            botsApplication = new TelegramBotsLongPollingApplication();
            botsApplication.registerBot(token, this);
            log.info("Telegram bot started");
        } catch (TelegramApiException e) {
            log.error("Telegram bot not started: {}", e.getMessage());
        }
    }

    @PreDestroy
    void stop() throws Exception {
        if (botsApplication != null) botsApplication.close();
    }

    @Override
    public void consume(Update update) {
        if (!update.hasMessage() || !update.getMessage().hasText()) return;
        String chatId = update.getMessage().getChatId().toString();
        try {
            telegramClient.execute(SendChatAction.builder().chatId(chatId).action(ActionType.TYPING.toString()).build());
            // One conversation memory per Telegram chat
            String answer = aiAgent.ask("telegram-" + chatId, update.getMessage().getText());
            for (int i = 0; i < answer.length(); i += MAX_MESSAGE_LENGTH) {
                String part = answer.substring(i, Math.min(answer.length(), i + MAX_MESSAGE_LENGTH));
                telegramClient.execute(SendMessage.builder().chatId(chatId).text(part).build());
            }
        } catch (Exception e) {
            log.error("Telegram message failed", e);
        }
    }
}
