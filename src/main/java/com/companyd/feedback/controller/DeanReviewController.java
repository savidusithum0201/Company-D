package com.companyd.feedback.controller;

import com.companyd.feedback.exception.AuthenticationException;
import com.companyd.feedback.exception.EmailDeliveryException;
import com.companyd.feedback.model.Report;
import com.companyd.feedback.service.ReportWorkflowService;
import com.companyd.feedback.service.ReportDeliveryService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/dean/reports")
public class DeanReviewController {

    private final ReportWorkflowService workflow;
    private final ReportDeliveryService deliveryService;

    public DeanReviewController(
            ReportWorkflowService workflow,
            ReportDeliveryService deliveryService) {

        this.workflow = workflow;
        this.deliveryService = deliveryService;
    }

    @GetMapping
    public String showReports(Model model, Authentication auth)
            throws AuthenticationException {

        model.addAttribute("reports",
                workflow.getPendingReports(auth));

        return "dean-reports";
    }

    @PostMapping("/decision")
    public String decide(
            @RequestParam String reportId,
            @RequestParam String comment,
            @RequestParam String decision,
            @RequestParam(defaultValue = "false") boolean confirmed,
            Authentication auth,
            RedirectAttributes redirect) {

        try {

            if (comment.isBlank() || comment.length() > 2000) {
                throw new IllegalArgumentException(
                        "Enter a valid review comment.");
            }

            if ("approve".equals(decision)) {

                if (!confirmed) {
                    throw new IllegalArgumentException(
                            "Tick the approval checkbox first.");
                }

                Report approved = workflow.approveReport(
                        reportId, comment, auth);

                try {

                    deliveryService.sendApprovedReport(approved);

                    redirect.addFlashAttribute("message",
                            "Report approved and emailed successfully.");

                } catch (EmailDeliveryException e) {

                    redirect.addFlashAttribute("message",
                            "Report approved, but email delivery failed.");
                }

            } else if ("reject".equals(decision)) {

                workflow.rejectReport(reportId, comment, auth);

                redirect.addFlashAttribute(
                        "message", "Report rejected successfully.");

            } else {

                throw new IllegalArgumentException("Invalid decision.");
            }

        } catch (AuthenticationException |
                 IllegalArgumentException |
                 IllegalStateException e) {

            redirect.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/dean/reports";
    }
}