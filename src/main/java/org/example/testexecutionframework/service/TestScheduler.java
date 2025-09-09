package org.example.testexecutionframework.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class TestScheduler {

    @Autowired
    private TestExecutionService testExecutionService;

    @Scheduled(cron = "*/30 * * * * ?") // Runs every 30 seconds
    public void runScheduledTest() {
        System.out.println("Running scheduled test...");
        testExecutionService.executeTest(1L); // Runs test case with ID 1
    }
}