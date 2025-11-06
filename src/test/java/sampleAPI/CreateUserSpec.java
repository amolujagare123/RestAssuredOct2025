package sampleAPI;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class CreateUserSpec {

    @Test
    public void createUserTest() {

        /*RestAssured.baseURI ="https://reqres.in";

        given().log().all()
                .header("x-api-key","reqres-free-v1")
                .header("Content-Type","application/json")
                .body("{\n" +
                        "    \"name\": \"Amol\",\n" +
                        "    \"job\": \"Test Engg\"\n" +
                        "}")
                .when().post("/api/users")
                .then().log().all().assertThat().statusCode(201);*/

        // step 1 : use RequestSpecBuilder object
        RequestSpecification requestSpec = new RequestSpecBuilder()
                .setBaseUri("https://reqres.in")
                .addHeader("x-api-key", "reqres-free-v1")
                .addHeader("Content-Type", "application/json")
                .build();

        // step 2
        RequestSpecification request = given().log().all().spec(requestSpec)
                .body("{\n" +
                "    \"name\": \"Amol\",\n" +
                "    \"job\": \"Test Engg\"\n" +
                "}");

        // step 3
        Response response = request.when().post("/api/users");

        // step 4 : use ResponseSpecBuilder object
        ResponseSpecification responseSpec = new ResponseSpecBuilder()
                .expectStatusCode(201)
                .build();

       // step 5
        String respStr = response.then().log().all().spec(responseSpec).extract().asString();

        System.out.println(respStr);
    }
}
