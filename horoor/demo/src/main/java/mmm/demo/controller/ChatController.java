package mmm.demo.controller;

import mmm.demo.request.PromptBody;
import mmm.demo.response.ApiResponse;
import mmm.demo.service.ChatBotService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/chat")
@CrossOrigin("*")
public class ChatController {

    private final ChatBotService chatBotService;

    public ChatController(ChatBotService chatBotService) {
        this.chatBotService = chatBotService;
    }

    @PostMapping("/bot/coin")
    public ResponseEntity<ApiResponse> getCoinRealtimeTime(@RequestBody PromptBody promptBody) {
        String aiResponse = chatBotService.simpleChat(promptBody.getPrompt());
        ApiResponse res = new ApiResponse(aiResponse, null);
        return ResponseEntity.ok(res);
    }
}
