//package com.promptify.controller;
//
//import com.promptify.dto.PromptRequest;
//import com.promptify.service.GeminiService;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/api")
//public class PromptController {
//
//    private final GeminiService geminiService;
//
//    public PromptController(GeminiService geminiService) {
//        this.geminiService = geminiService;
//    }
//
//    @GetMapping("/generate")
//    public String generatePrompt(@RequestParam String input) {
//        return geminiService.generatePrompt(input);
//    }
//
//
//    //unnecessary
//    @GetMapping("/health")
//    public String health() {
//        return "Promptify backend is up...";
//    }
//    @PostMapping("/echo")
//    public String echo(@RequestBody String input) {
//        return "You said: " + input;
//    }
//
//
//    @GetMapping("/hello")
//    public String hello() {
//        return "Hello from Promptify!";
//    }
//
//
//    //mew
//    @PostMapping("/generate-prompt")
//    public String generatePrompt(@RequestBody PromptRequest request) {
//        return "Category: " + request.getCategory() +
//                " | Input: " + request.getInput();
//    }
//
//
//
//
//
//    // Career help
//    @PostMapping("/career")
//    public String careerHelp(@RequestBody PromptRequest request) {
//        return "Career Help Prompt: Based on your request [" + request.getInput() + "]";
//    }
//
//    // Education help
//    @PostMapping("/education")
//    public String educationHelp(@RequestBody PromptRequest request) {
//        return "Education Prompt: Based on your request [" + request.getInput() + "]";
//    }
//
//    // Healthcare help
//    @PostMapping("/healthcare")
//    public String healthcareHelp(@RequestBody PromptRequest request) {
//        return "Healthcare Prompt: Based on your request [" + request.getInput() + "]";
//    }
//
//    // Travel planning
//    @PostMapping("/travel")
//    public String travelHelp(@RequestBody PromptRequest request) {
//        return "Travel Planning Prompt: Based on your request [" + request.getInput() + "]";
//    }
//
//    // Business tasks
//    @PostMapping("/business")
//    public String businessHelp(@RequestBody PromptRequest request) {
//        return "Business Task Prompt: Based on your request [" + request.getInput() + "]";
//    }
//
//
//
//
//
//
//
//
//}






    package com.promptify.controller;
    import com.promptify.dto.PromptRequest;
    import com.promptify.service.GeminiService;
    import org.springframework.web.bind.annotation.*;

//@RestController
//@RequestMapping("/api")
//public class PromptController {
//
//    private final GeminiService geminiService;
//
//    public PromptController(GeminiService geminiService) {
//        this.geminiService = geminiService;
//    }
//
//    @PostMapping("/prompt")
//    public String generatePrompt(@RequestBody PromptRequest request) {
//        return geminiService.generateContent(
//                request.getCategory() + " request: " + request.getInput()
//        );
//    }
//}



@RestController
@RequestMapping("/api")
public class PromptController {

    private final GeminiService geminiService;

    public PromptController(GeminiService geminiService) {
        this.geminiService = geminiService;
    }

    // 1. JSON input
    @PostMapping(value = "/prompt", consumes = "application/json")
    public String generatePromptJson(@RequestBody PromptRequest request) {
        return geminiService.generateContent(request.getInput());
    }

    // 2. Form-data input
    @PostMapping(value = "/prompt", consumes = "multipart/form-data")
    public String generatePromptForm(@RequestParam("input") String input) {
        return geminiService.generateContent(input);
    }
}
