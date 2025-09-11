package org.example.testexecutionframework.controller;

import org.example.testexecutionframework.entity.TestResult;
import org.example.testexecutionframework.service.TestExecutionService;
import org.example.testexecutionframework.service.TestReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody; // Import RequestBody
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/tests")
public class TestExecutionController {

    @Autowired
    private TestExecutionService testExecutionService;

    @Autowired
    private TestReportService testReportService;

    @PostMapping("/run/{id}")
    public TestResult runTest(@PathVariable Long id) {
        try {
            return testExecutionService.executeTest(id).get();
        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException("Test execution failed", e);
        }
    }

    // New method to run multiple tests in parallel
    @PostMapping("/runMultiple")
    public List<String> runMultipleTests(@RequestBody List<Long> testIds) {
        // Trigger the execution of each test case asynchronously
        testIds.stream()
                .map(id -> testExecutionService.executeTest(id))
                .collect(Collectors.toList());

        // Return a response immediately without waiting for test completion
        return testIds.stream()
                .map(id -> "Test with ID " + id + " submitted for parallel execution.")
                .collect(Collectors.toList());
    }

    @GetMapping("/report/generate")
    public String generateReport() {
        testReportService.generateCsvReport();
        return "Report generated successfully! Check your project directory.";
    }
}