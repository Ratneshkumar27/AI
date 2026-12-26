package Campus.example.Campus_Cover.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import Campus.example.Campus_Cover.Model.Chat_log;
import Campus.example.Campus_Cover.Service.ChatService;

@RestController
@CrossOrigin(origins = "*")
public class Controllera_Chat {
    @Autowired
          private ChatService chatService;

          
              @GetMapping("/chatlogs")
              public List<Chat_log> getChatLogs() {
                  return chatService.getChatLogs();
              }
              @PostMapping("/chat")
public void addChat(@RequestBody Chat_log chat) {
    System.out.println("Received chat message: " + chat.getMessage());
     chatService.addChat(chat);
}

            }
