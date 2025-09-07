//package com.promptify.service;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//import org.springframework.web.reactive.function.client.WebClient;
//import reactor.core.publisher.Mono;
//
//@Service
//public class GeminiService {
//
//    private final WebClient webClient;
//
//    @Value("${gemini.api.key}")
//    private String apiKey;
//
//    public GeminiService(WebClient.Builder builder) {
//        this.webClient = builder.baseUrl("https://generativelanguage.googleapis.com/v1beta").build();
//    }
//
//    public String generatePrompt(String userInput) {
//        String endpoint = "/models/gemini-1.5-flash:generateContent?key=" + apiKey;
//
//        String requestBody = """
//        {
//          "contents": [
//            {
//              "parts": [
//                {"text": "Convert the following request into a useful ChatGPT prompt: %s"}
//              ]
//            }
//          ]
//        }
//        """.formatted(userInput);
//
//        return webClient.post()
//                .uri(endpoint)
//                .header("Content-Type", "application/json")
//                .bodyValue(requestBody)
//                .retrieve()
//                .bodyToMono(String.class) // Gemini returns JSON
//                .onErrorResume(e -> Mono.just("{\"error\":\"" + e.getMessage() + "\"}"))
//                .block(); // blocking for simplicity (good enough for now)
//    }
//}

package com.promptify.service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
@Service
public class GeminiService {

    private final Client client;

    public GeminiService(@Value("${gemini.api.key}") String apiKey) {
        this.client = Client.builder()
                .apiKey(apiKey)
                .build(); // no .model() here
    }

    public String generateContent(String input) {
        GenerateContentResponse response = client.models.generateContent("gemini-2.0-flash", input, null);
        return response.text();
    }
}


