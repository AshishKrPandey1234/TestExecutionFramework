package org.example.testexecutionframework.service;

import org.example.testexecutionframework.entity.TestResult;
import org.example.testexecutionframework.repository.TestResultRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

@Service
public class TestReportService {

    @Autowired
    private TestResultRepository testResultRepository;

    public void generateCsvReport() {
        try (FileWriter writer = new FileWriter("test_report.csv")) {
            // Write the CSV header
            writer.write("id,status,errorMessage,executionTime,testCaseId\n");

            // Fetch all test results from the database
            List<TestResult> results = testResultRepository.findAll();

            // Write each result to the CSV file
            for (TestResult result : results) {
                writer.write(String.format("%s,%s,%s,%d,%s\n",
                        result.getId(),
                        result.getStatus(),
                        result.getErrorMessage(),
                        result.getExecutionTime(),
                        result.getTestCase().getId())); // Corrected to get the test case ID
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}