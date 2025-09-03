package com.example.task_tracker.service;

import com.example.task_tracker.model.Status;
import com.example.task_tracker.repository.StatusRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StatusService {

    private final StatusRepository statusRepository;

    // Submit status
    public boolean submitStatus(String employeeId, Status status) {
        LocalDate today = LocalDate.now();

        boolean alreadySubmitted = statusRepository.existsByEmployeeIdAndSubmittedAtBetween(
                employeeId,
                today.atStartOfDay(),
                today.plusDays(1).atStartOfDay()
        );

        if (alreadySubmitted) {
            return false;
        }

        status.setEmployeeId(employeeId);
        status.setSubmittedAt(LocalDateTime.now());
        statusRepository.save(status);
        return true;
    }
    public List<Status> getStatusesForUser(String employeeId) {
        return statusRepository.findByEmployeeId(employeeId);
    }

    // Get all statuses
    public List<Status> getAllStatuses() {
        return statusRepository.findAll();
    }

    // Filter statuses by employeeId and/or date
    public List<Status> filterStatuses(String employeeId, LocalDate date) {
        if (employeeId != null && date != null) {
            return statusRepository.findByEmployeeIdAndSubmittedAtBetween(
                    employeeId,
                    date.atStartOfDay(),
                    date.plusDays(1).atStartOfDay()
            );
        } else if (employeeId != null) {
            return statusRepository.findByEmployeeId(employeeId);
        } else if (date != null) {
            return statusRepository.findBySubmittedAtBetween(
                    date.atStartOfDay(),
                    date.plusDays(1).atStartOfDay()
            );
        } else {
            return statusRepository.findAll();
        }
    }

    // TLController helper for filtering
    public List<Status> getFilteredStatuses(String employeeId, String dateStr) {
        LocalDate date = null;
        if (dateStr != null && !dateStr.isEmpty()) {
            date = LocalDate.parse(dateStr);
        }
        return filterStatuses(employeeId, date);
    }

    // Other utility methods
    public Status getStatusById(Long id) {
        return statusRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Status not found"));
    }

    public void updateStatus(Status status) {
        statusRepository.save(status);
    }

    public void deleteStatus(Long id) {
        statusRepository.deleteById(id);
    }
}
