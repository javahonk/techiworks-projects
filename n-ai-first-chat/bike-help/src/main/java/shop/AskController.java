package shop;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class AskController {
    private final ChatClient chat;

    public AskController(ChatClient.Builder builder) {
        this.chat = builder
                .defaultSystem("You help in a bike repair shop. Answer in one or two sentences.")
                .build();
    }

    record Question(String text) { }
    record Answer(String text) { }

    @PostMapping("/ask")
    Answer ask(@RequestBody Question question) {
        if (question.text() == null || question.text().isBlank()
                || question.text().length() > 1000) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "1 to 1000 characters");
        }
        return new Answer(chat.prompt().user(question.text()).call().content());
    }
}
