package tests;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;

public class Starter {
    @Test
    public void testOne() {
        RequestSpecBuilder builder = new RequestSpecBuilder();
        builder.addHeader("x-api-key", "free_user_3CzQJbv2jaMrSlHEYgx7DsU8Eie");

        RestAssured.requestSpecification = builder.build();


        Response response = get("https://reqres.in/api/users?page=2\n" +
                "\n");
        System.out.println(response.getTime());
        System.out.println(response.getBody().asString());
        System.out.println(response.getContentType());
        System.out.println(response.getHeader("content-type"));
        int statusCode = response.getStatusCode();
        Assert.assertEquals(statusCode, 200);

    }

    @Test
    public void testTwo() {
        baseURI = "https://reqres.in/api";

        given().
                header("x-api-key", "free_user_3CzQJbv2jaMrSlHEYgx7DsU8Eie")
                .get("/users?page=2").then()
                .body("data[0].id", equalTo(7)).log().all();

    }
}
