package org.example.testexecutionframework.service;

import org.example.testexecutionframework.entity.TestCase;
import org.example.testexecutionframework.entity.TestResult;
import org.example.testexecutionframework.repository.TestCaseRepository;
import org.example.testexecutionframework.repository.TestResultRepository;
import org.example.testexecutionframework.tests.api.ReqResApiTest;
import org.example.testexecutionframework.tests.ui.BlazeDemoTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.AsyncResult;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.concurrent.Future;

@Service
public class TestExecutionService {

    @Autowired
    private TestCaseRepository testCaseRepository;

    @Autowired
    private TestResultRepository testResultRepository;

    @Async("testExecutor") // Added this annotation to enable async execution
    public Future<TestResult> executeTest(Long id) {
        TestCase testCase = testCaseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid test case ID: " + id));

        String testStatus = "FAILED";
        String errorMessage = null;

        try {
            if ("UI".equalsIgnoreCase(testCase.getType())) {
                System.out.println("Executing UI test for URL: " + testCase.getUrl());
                String resultMessage = BlazeDemoTest.runTest(testCase.getUrl());
                if ("PASSED".equals(resultMessage)) {
                    testStatus = "PASSED";
                } else {
                    errorMessage = resultMessage;
                }
            } else if ("API".equalsIgnoreCase(testCase.getType())) {
                System.out.println("Executing API test for URL: " + testCase.getUrl());
                boolean testPassed = ReqResApiTest.runTest(testCase.getUrl(), testCase.getMethod(), testCase.getRequestBody());
                testStatus = testPassed ? "PASSED" : "FAILED";
            }
        } catch (Exception e) {
            e.printStackTrace();
            errorMessage = "An unexpected error occurred during test execution: " + e.getMessage();
        }

        TestResult result = new TestResult();
        result.setTestCase(testCase);
        result.setStatus(testStatus);
        result.setErrorMessage(errorMessage);
        result.setTimestamp(LocalDateTime.now());
        testResultRepository.save(result);

        // Wrap the result in an AsyncResult to return a Future
        return new AsyncResult<>(result);
    }
}