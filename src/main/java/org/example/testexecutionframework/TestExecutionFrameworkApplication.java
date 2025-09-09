package org.example.testexecutionframework;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync//enable asynchronous method calls, which are the foundation of parallel execution in Spring,
public class TestExecutionFrameworkApplication {

    public static void main(String[] args) {
        SpringApplication.run(TestExecutionFrameworkApplication.class, args);
    }
}