package CollegeEventAssistant.controller;

import CollegeEventAssistant.service.GroqService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
public class AIController {

    private final GroqService groqService;

    public AIController(GroqService groqService) {
        this.groqService = groqService;
    }

    @GetMapping("/ask")
    public String askAI(@RequestParam String question) {
        return groqService.askQuestion(question);
    }
}