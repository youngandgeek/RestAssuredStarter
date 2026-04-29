package tests;

import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;
import static java.lang.Math.log;
import static org.hamcrest.Matchers.*;


public class GetExample {
    @Test
    void getName() {
        baseURI = "https://reqres.in/api";
        given().header("x-api-key", "free_user_3CzQJbv2jaMrSlHEYgx7DsU8Eie")
                .get("/users?page=2")
                .then()
                .body("data[1].first_name", equalTo("Lindsay"))
                .body("data.first_name", hasItems("Lindsay", "Tobias"));


    }
}
