package com.carefinder.carefinder.controller;

import com.carefinder.carefinder.model.Feedback;
import com.carefinder.carefinder.repository.FeedbackRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/feedback")
@CrossOrigin(origins = "*")
public class FeedbackController {

    private final FeedbackRepository feedbackRepo;

    public FeedbackController(FeedbackRepository feedbackRepo) {
        this.feedbackRepo = feedbackRepo;
    }

    @PostMapping
    public Feedback addFeedback(@RequestBody Feedback feedback) {
        return feedbackRepo.save(feedback);
    }

    @GetMapping
    public List<Feedback> getFeedback() {
        // Return latest 6 feedbacks (optional)
        return feedbackRepo.findAll().stream()
                .sorted((a, b) -> b.getId().compareTo(a.getId()))
                .limit(6)
                .toList();
    }
}
