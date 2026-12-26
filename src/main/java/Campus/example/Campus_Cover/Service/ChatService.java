package Campus.example.Campus_Cover.Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import Campus.example.Campus_Cover.Model.Chat_log;
import Campus.example.Campus_Cover.Repository.Chat_log_repo;

@Service
public class ChatService {
    @Autowired
    private Chat_log_repo repo;

    public List<Chat_log> getChatLogs() {
        return repo.getChatLogs();
    }

    public void addChat(Chat_log chat) {
        if (chat == null) {
            throw new IllegalArgumentException("Chat object is required");
        }

        if (chat.getMessage() == null || chat.getMessage().isBlank()) {
            throw new IllegalArgumentException("Message cannot be empty");
        }

        chat.setMessage(chat.getMessage().trim());
        repo.addChat(chat);
    }

    public void addExchange(Chat_log chat, String assistantMessage) {
        if (chat == null) {
            throw new IllegalArgumentException("Chat object is required");
        }
        if (chat.getMessage() == null || chat.getMessage().isBlank()) {
            throw new IllegalArgumentException("Message cannot be empty");
        }
        if (assistantMessage == null || assistantMessage.isBlank()) {
            throw new IllegalArgumentException("Assistant response cannot be empty");
        }

        chat.setMessage(chat.getMessage().trim());
        repo.addExchange(chat, assistantMessage);
    }
}