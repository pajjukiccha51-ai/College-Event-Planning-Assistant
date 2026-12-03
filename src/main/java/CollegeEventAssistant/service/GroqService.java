package CollegeEventAssistant.service;

import dev.langchain4j.model.chat.ChatModel;
import org.springframework.stereotype.Service;

@Service
public class GroqService {

    private final ChatModel chatModel;

    public GroqService(ChatModel chatModel) {
        this.chatModel = chatModel;
    }

    public String askQuestion(String question) {
        return chatModel.chat(question);
    }
}