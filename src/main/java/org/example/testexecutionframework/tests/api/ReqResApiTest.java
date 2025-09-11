package org.example.testexecutionframework.tests.api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.http.ContentType;
import java.util.UUID;

public class ReqResApiTest {

    public static boolean runTest(String url, String method, String requestBody) {
        System.out.println("Executing API test for URL: " + url + " and Method: " + method);
        try {
            Response response = null;
            switch (method.toUpperCase()) {
                case "GET":
                    response = RestAssured.get(url);
                    break;
                case "POST":
                    String uniqueEmail = "testuser_" + UUID.randomUUID().toString() + "@example.com";
                    String updatedRequestBody = requestBody.replaceFirst("testuser@example.com", uniqueEmail);
                    response = RestAssured.given()
                            .contentType(ContentType.JSON)
                            .body(updatedRequestBody)
                            .when()
                            .post(url);
                    break;
                case "PUT":
                    response = RestAssured.given()
                            .contentType(ContentType.JSON)
                            .body(requestBody)
                            .when()
                            .put(url);
                    break;
                // Add this new case for the PATCH method
                case "PATCH":
                    response = RestAssured.given()
                            .contentType(ContentType.JSON)
                            .body(requestBody)
                            .when()
                            .patch(url);
                    break;
                case "DELETE":
                    response = RestAssured.delete(url);
                    break;
                default:
                    System.out.println("Invalid HTTP method: " + method);
                    return false;
            }
            return response != null && (response.getStatusCode() >= 200 && response.getStatusCode() < 300);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}