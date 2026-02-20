package mmm.demo.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import mmm.demo.model.CoinDTO;
import mmm.demo.response.ApiResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class Chatbotrservice implements ChatBotService {

    @Value("${openrouter.api.key}")
    private String apiKey;

    @Value("${openrouter.url}")
    private String apiUrl;

    @Value("${openrouter.model}")
    private String model;

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public ApiResponse getCoinDetails(String coinName) {
        return null;
    }

    @Override
    public CoinDTO getCoinByName(String coinName) {
        return null;
    }

    public String simpleChat(String prompt) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(apiKey);
            headers.set("HTTP-Referer", "http://localhost");
            headers.set("X-Title", "SpringBot");

            String requestBody = """
                    {
                      "model": "%s",
                      "messages": [
                        { "role": "user", "content": "%s" }
                      ]
                    }
                    """.formatted(model, prompt.replace("\"", "\\\""));

            HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

            ResponseEntity<String> response = restTemplate.postForEntity(
                    apiUrl,
                    entity,
                    String.class
            );

            JsonNode root = objectMapper.readTree(response.getBody());
            String aiResponse = root.path("choices")
                    .get(0)
                    .path("message")
                    .path("content")
                    .asText();

            System.out.println("AI Response: " + aiResponse); // 🔹 log for debugging
            return aiResponse;

        } catch (Exception e) {
            e.printStackTrace();
            return "Error communicating with OpenRouter: " + e.getMessage();
        }
    }
}
