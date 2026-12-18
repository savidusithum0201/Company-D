package com.companyd.feedback.controller;

import com.companyd.feedback.model.Response;
import com.companyd.feedback.service.ResponseService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/feedback")
public class FeedbackController {

    private final ResponseService responseService;

    // Constructor
    public FeedbackController(ResponseService responseService) {
        this.responseService = responseService;
    }

    // Display feedback form
    @GetMapping
    public String showFeedbackForm() {
        return "feedback";
    }

    // Submit feedback
    @PostMapping("/submit")
    public String submitFeedback(@ModelAttribute Response response) {

        responseService.saveResponse(response);

        return "redirect:/feedback/success";
    }

    // Display submission confirmation
    @GetMapping("/success")
    public String showSuccessPage() {
        return "success";
    }
}
