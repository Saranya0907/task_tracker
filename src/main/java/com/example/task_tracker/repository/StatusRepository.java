package com.example.task_tracker.repository;

import com.example.task_tracker.model.Status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface StatusRepository extends JpaRepository<Status, Long> {

    List<Status> findByEmployeeId(String employeeId);

    List<Status> findBySubmittedAtBetween(LocalDateTime start, LocalDateTime end);

    List<Status> findByEmployeeIdAndSubmittedAtBetween(String employeeId, LocalDateTime start, LocalDateTime end);

    List<Status> findByEmployeeIdNot(String employeeId);

    boolean existsByEmployeeIdAndSubmittedAtBetween(String employeeId, LocalDateTime start, LocalDateTime end);
}
