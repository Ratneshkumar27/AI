package Campus.example.Campus_Cover.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import Campus.example.Campus_Cover.Model.Chat_log;
import Campus.example.Campus_Cover.Model.Knowledge;
import Campus.example.Campus_Cover.Service.ChatService;
import Campus.example.Campus_Cover.Service.Knowledge_service;
@RestController
@CrossOrigin(origins = "*")
public class Controller_Knowledge {
    @Autowired
    private Knowledge_service knowledgeService;
    @Autowired
    private ChatService chatService;

    @PostMapping("/knowledge")
    public boolean addKnowledge(@RequestBody Knowledge knowledge) {
        return knowledgeService.addKnowledge(knowledge);
    }

    @GetMapping("/knowledge/{indent}")
    public List<Knowledge> getByIndent(@PathVariable String indent) {
        return knowledgeService.getbyindent(indent);
    }

    @PostMapping("/response")
    public String getResponse(@RequestBody Chat_log chat) {
        String answer = knowledgeService.getResponse(chat.getMessage());
        chatService.addExchange(chat, answer);
        return answer;
    }
}
