package com.example.task_tracker.controller;

import com.example.task_tracker.model.Status;
import com.example.task_tracker.service.StatusService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/tl")
public class TLController {

    private final StatusService statusService;

    public TLController(StatusService statusService) {
        this.statusService = statusService;
    }

    // GET: TL Dashboard
    @GetMapping("/dashboard")
    public String tlDashboard(Authentication auth, Model model) {
        model.addAttribute("status", new Status());
        model.addAttribute("username", auth.getName());

        // TL sees all statuses
        List<Status> statuses = statusService.getAllStatuses();
        model.addAttribute("statuses", statuses);

        return "tl_dashboard"; // matches template tl_dashboard.html
    }

    // POST: Submit TL Status
    @PostMapping("/status/save")
    public String saveStatus(@ModelAttribute("status") Status status, Authentication auth) {
        String employeeId = auth.getName();
        statusService.submitStatus(employeeId, status);

        return "redirect:/tl/dashboard";
    }

    // GET: Filter members (optional)
    @GetMapping("/member-status")
    public String filterMemberStatus(@RequestParam(required = false) String employeeId,
                                     @RequestParam(required = false) String date,
                                     Authentication auth,
                                     Model model) {

        List<Status> statuses = statusService.getFilteredStatuses(employeeId, date);
        model.addAttribute("statuses", statuses);
        model.addAttribute("status", new Status());
        model.addAttribute("username", auth.getName());

        return "tl_dashboard"; // reuse the same template
    }

    // ✅ GET: Show edit form for a status
    @GetMapping("/status/edit/{id}")
    public String editStatusForm(@PathVariable Long id, Model model) {
        Status status = statusService.getStatusById(id);
        model.addAttribute("status", status);
        return "tl_edit_status"; // template for editing status
    }

    // ✅ POST: Update status
    @PostMapping("/status/update")
    public String updateStatus(@ModelAttribute("status") Status status) {
        statusService.updateStatus(status);
        return "redirect:/tl/dashboard";
    }
}
