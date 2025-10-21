package SpringAI.Haardik;

import org.springframework.ai.anthropic.AnthropicChatModel;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/anthropic")
@CrossOrigin("*") //Since UI is running on a different port, so I haven mentioned that port over here.
/*Your comment is mostly correct. By using @CrossOrigin("*"), you are allowing requests from any origin, which is
useful when your UI (frontend) runs on a different port or domain than your backend. However, for better security,
it's recommended to specify the exact origin (e.g., @CrossOrigin("http://localhost:3000")) instead of using "*" in
production.*/
public class AnthropicController {
    /*The chatClient is used as an abstraction to interact with AI chat models
    (like Anthropic). It simplifies sending prompts (messages) to the model and
    receiving responses, handling the underlying API calls and response parsing
    for you. This makes it easier to integrate AI chat functionality into your
    application without dealing directly with low-level model details.*/
    private ChatClient chatClient;

    //Basically, I don't have to manually create a new object every time. It will just do it by itself automatically?
    /*Yes, that's correct. With constructor injection in Spring Boot, you don't need to manually create a new
    OpenAiChatModel object. Spring will automatically create and provide the required object when it creates the
    OpenAIController for you. This is called dependency injection.*/
    public AnthropicController(AnthropicChatModel chatModel) {
        /*This line initializes the chatClient field by creating a new ChatClient
        instance using the provided chatModel. The ChatClient.create(chatModel)
        method wraps the AnthropicChatModel so you can easily send prompts and
        receive responses from the AI model through a higher-level API.*/
        this.chatClient = ChatClient.create(chatModel);
    }

    @GetMapping("/{message}")
    public ResponseEntity<String> getAnswer(@PathVariable String message){
        String response = chatClient
                .prompt(message)
                .call()
                .content();

        return ResponseEntity.ok(response);
    }
}

/*
package SpringAI.Haardik;

import org.springframework.ai.anthropic.AnthropicChatModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/anthropic")
@CrossOrigin("*") //Since UI is running on a different port, so I haven mentioned that port over here.
/*Your comment is mostly correct. By using @CrossOrigin("*"), you are allowing requests from any origin, which is
useful when your UI (frontend) runs on a different port or domain than your backend. However, for better security,
it's recommended to specify the exact origin (e.g., @CrossOrigin("http://localhost:3000")) instead of using "*" in
production.
public class AnthropicController {
    private AnthropicChatModel chatModel;

    //Basically, I don't have to manually create a new object every time. It will just do it by itself automatically?
    /*Yes, that's correct. With constructor injection in Spring Boot, you don't need to manually create a new
    OpenAiChatModel object. Spring will automatically create and provide the required object when it creates the
    OpenAIController for you. This is called dependency injection.
    public AnthropicController(AnthropicChatModel chatModel) {
        this.chatModel = chatModel;
    }

    @GetMapping("/{message}")
    public ResponseEntity<String> getAnswer(@PathVariable String message){
        String response = chatModel.call(message);

        return ResponseEntity.ok(response);
    }
}

 */
