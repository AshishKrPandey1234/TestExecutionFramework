package org.example.testexecutionframework.tests.api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.http.ContentType;

public class ReqResApiTest {

    public static boolean runTest(String url, String method, String requestBody) {
        try {
            Response response = null;
            switch (method.toUpperCase()) {
                case "GET":
                    response = RestAssured.get(url);
                    break;
                case "POST":
                    response = RestAssured.given()
                            .contentType(ContentType.JSON)
                            .body(requestBody)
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
