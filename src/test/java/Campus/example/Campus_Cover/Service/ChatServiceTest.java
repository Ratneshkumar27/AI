package Campus.example.Campus_Cover.Service;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import Campus.example.Campus_Cover.Model.Chat_log;
import Campus.example.Campus_Cover.Repository.Chat_log_repo;

@ExtendWith(MockitoExtension.class)
class ChatServiceTest {
    @Mock
    private Chat_log_repo repo;

    @InjectMocks
    private ChatService service;

    @Test
    void savesUserQuestionAndAssistantAnswerAsOneExchange() {
        Chat_log chat = new Chat_log();
        chat.setUserID(1);
        chat.setGroupID(1);
        chat.setMessage("  When is exam week?  ");

        service.addExchange(chat, "Exam week begins Monday.");

        verify(repo).addExchange(chat, "Exam week begins Monday.");
    }

    @Test
    void rejectsBlankQuestionInsteadOfSilentlySkippingHistory() {
        Chat_log chat = new Chat_log();
        chat.setMessage("   ");

        assertThrows(IllegalArgumentException.class, () -> service.addExchange(chat, "Answer"));
    }
}
