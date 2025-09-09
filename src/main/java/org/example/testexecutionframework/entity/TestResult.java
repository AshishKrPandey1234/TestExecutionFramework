package org.example.testexecutionframework.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TestResult {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String status;
    private String errorMessage;
    private String screenshotPath;

    // Add this field to your TestResult entity
    private Long executionTime;

    @ManyToOne
    @JoinColumn(name = "test_case_id")
    private TestCase testCase;

    private LocalDateTime timestamp;
}