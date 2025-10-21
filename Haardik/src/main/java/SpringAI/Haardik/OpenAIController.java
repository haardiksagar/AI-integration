package SpringAI.Haardik;

import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/openai")
@CrossOrigin("*") //Since UI is running on a different port, so I haven mentioned that port over here.
/*Your comment is mostly correct. By using @CrossOrigin("*"), you are allowing requests from any origin, which is
useful when your UI (frontend) runs on a different port or domain than your backend. However, for better security,
it's recommended to specify the exact origin (e.g., @CrossOrigin("http://localhost:3000")) instead of using "*" in
production.*/
public class OpenAIController {
    private OpenAiChatModel chatModel;

    //Basically, I don't have to manually create a new object every time. It will just do it by itself automatically?
    /*Yes, that's correct. With constructor injection in Spring Boot, you don't need to manually create a new
    OpenAiChatModel object. Spring will automatically create and provide the required object when it creates the
    OpenAIController for you. This is called dependency injection.*/
    public OpenAIController(OpenAiChatModel chatModel) {
        this.chatModel = chatModel;
    }

    @GetMapping("/{message}")
    public ResponseEntity<String> getAnswer(@PathVariable String message){
        String response = chatModel.call(message);

        return ResponseEntity.ok(response);
    }
}
