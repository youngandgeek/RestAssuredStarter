package tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class PutExample {
    private int createdProductId;

    @Test
    public void testCreateProduct() {
        baseURI = "https://reqres.in/api";
        JSONObject jsonObject = new JSONObject();

        String productJson = """
                {
                  "name": "4 TB Hard drive",
                  "price": 290.2,
                  "category": "electronics",
                  "in_stock": true
                
                }   """;

        given().header("x-api-key", "free_user_3CzQJbv2jaMrSlHEYgx7DsU8Eie").
                contentType("application/json")
                .body(productJson)
                .when()
                .post("/products?page=1")
                .then()
                .log().all()
                .statusCode(201).body("name", equalTo("4 TB Hard drive"));
    }
}
