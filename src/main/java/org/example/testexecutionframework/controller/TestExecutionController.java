package org.example.testexecutionframework.controller;

import org.example.testexecutionframework.entity.TestResult;
import org.example.testexecutionframework.service.TestExecutionService;
import org.example.testexecutionframework.service.TestReportService; // Import the new service
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping; // Import GetMapping
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.ExecutionException;

@RestController
@RequestMapping("/tests")
public class TestExecutionController {

    @Autowired
    private TestExecutionService testExecutionService;

    @Autowired
    private TestReportService testReportService; // Autowire the new service

    @PostMapping("/run/{id}")
    public TestResult runTest(@PathVariable Long id) {
        try {
            return testExecutionService.executeTest(id).get();
        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException("Test execution failed", e);
        }
    }

    // Add this new endpoint to generate the report
    @GetMapping("/report/generate")
    public String generateReport() {
        testReportService.generateCsvReport();
        return "Report generated successfully! Check your project directory.";
    }
}