package org.example.testexecutionframework; // or a config sub-package

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import java.util.concurrent.Executor;

@Configuration
public class ThreadPoolConfig {

    @Bean(name = "testExecutor")
    public Executor testExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        // Sets the number of threads to maintain in the pool
        executor.setCorePoolSize(5);
        // Sets the maximum number of threads
        executor.setMaxPoolSize(10);
        // Sets the capacity of the queue for holding tasks
        executor.setQueueCapacity(500);
        // Sets a prefix for the names of the threads
        executor.setThreadNamePrefix("TestExecution-");
        executor.initialize();
        return executor;
    }
}