package org.example.testexecutionframework.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TestCase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String type; // e.g., "UI" or "API"
    private String url;
    private String method; // HTTP method for API tests (e.g., "GET", "POST")
    private String requestBody; // JSON request body for POST/PUT requests
    private String expectedStatus; // Expected HTTP status code
}

