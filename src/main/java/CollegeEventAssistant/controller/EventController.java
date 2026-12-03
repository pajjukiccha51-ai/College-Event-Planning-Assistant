package CollegeEventAssistant.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import CollegeEventAssistant.service.GroqService;

@Controller
public class EventController {

    private final GroqService groqService;

    public EventController(GroqService groqService) {
        this.groqService = groqService;
    }

    @GetMapping("/")
    public String showForm() {
        return "event-form";
    }

    @PostMapping("/generate")
    public String generateProposal(
            @RequestParam String eventName,
            @RequestParam String eventType,
            @RequestParam int participants,
            @RequestParam double budget,
            @RequestParam String venue,
            @RequestParam String description,
            Model model) {

        String prompt = """
                You are a professional college event planner.

                Create a clear initial proposal for this college event.

                Event Name: %s
                Event Type: %s
                Number of Participants: %d
                Estimated Budget: Rs. %.2f
                Venue Requirements: %s
                Event Description: %s

                Include:
                1. Event objectives
                2. Suggested event schedule
                3. Venue and equipment requirements
                4. Estimated budget breakdown
                5. Organizing team responsibilities
                6. Safety and crowd management suggestions
                7. Important assumptions and recommendations

                Keep the proposal practical and suitable for a college.
                Do not claim that the budget or venue has been officially approved.
                """.formatted(
                eventName, eventType, participants,
                budget, venue, description
        );

        String proposal = groqService.askQuestion(prompt);

        model.addAttribute("eventName", eventName);
        model.addAttribute("proposal", proposal);

        return "event-result";
    }
}