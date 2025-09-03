package com.example.task_tracker.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "status")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder


public class Status {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "employee_id")
    private String employeeId;
    // Timesheet status: FILLED / NOT_FILLED
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FillStatus timesheet;

    // PPM status: FILLED / NOT_FILLED
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FillStatus ppm;

    // Work mode: WFO / WFH / LEAVE
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private WorkMode workMode;

    @Column(nullable = false, updatable = false)
    private LocalDateTime submittedAt = LocalDateTime.now();

//    // Link to the User who submitted this status
//    @ManyToOne
//    @JoinColumn(name = "employee_id", referencedColumnName = "employeeId")
//    private User user;

    // Enums
    public enum FillStatus {
        FILLED,
        NOT_FILLED
    }

    public enum WorkMode {
        WFO,
        WFH,
        LEAVE
    }
}
