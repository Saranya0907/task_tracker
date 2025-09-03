package com.example.task_tracker.controller;

import com.example.task_tracker.model.Status;
import com.example.task_tracker.service.StatusService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class DashboardController {

    private final StatusService statusService;

    public DashboardController(StatusService statusService) {
        this.statusService = statusService;
    }

    // GET: Member Dashboard
    @GetMapping("/dashboard")
    public String memberDashboard(Authentication auth, Model model) {
        String employeeId = auth.getName();

        model.addAttribute("status", new Status());
        model.addAttribute("username", employeeId);

        List<Status> statuses = statusService.getStatusesForUser(employeeId);
        model.addAttribute("statuses", statuses);

        return "dashboard"; // dashboard.html
    }

    // POST: Member submits status
    @PostMapping("/status/save")
    public String submitMemberStatus(@ModelAttribute("status") Status status,
                                     Authentication auth,
                                     Model model) {
        String employeeId = auth.getName();

        boolean submitted = statusService.submitStatus(employeeId, status);

        model.addAttribute("status", new Status());
        model.addAttribute("username", employeeId);

        List<Status> statuses = statusService.getStatusesForUser(employeeId);
        model.addAttribute("statuses", statuses);

        // Optional success message
        if (submitted) {
            model.addAttribute("message", "Status submitted successfully!");
        } else {
            model.addAttribute("message", "You have already submitted status today!");
        }

        return "dashboard"; // render the member dashboard again
    }
}
