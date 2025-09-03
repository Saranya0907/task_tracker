package com.example.task_tracker.controller;

import com.example.task_tracker.model.Status;
import com.example.task_tracker.service.StatusService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/status")
public class StatusController {

    private final StatusService statusService;

    // Submit new status
    @PostMapping("/submit")
    public String submitStatus(@ModelAttribute Status status,
                               Principal principal,
                               RedirectAttributes redirectAttributes) {
        String employeeId = principal.getName();
        statusService.submitStatus(employeeId, status); // ✅ correct order
        redirectAttributes.addFlashAttribute("successMessage", "Status submitted successfully!");
        return "redirect:/dashboard";
    }

    // View all statuses (for TL/Manager)
    @GetMapping("/all")
    public String getAllStatuses(Model model) {
        List<Status> statuses = statusService.getAllStatuses();
        model.addAttribute("statuses", statuses);
        return "all_statuses"; // thymeleaf template
    }
}
