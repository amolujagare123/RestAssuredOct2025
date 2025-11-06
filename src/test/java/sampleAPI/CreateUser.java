package sampleAPI;

import io.restassured.RestAssured;

import static io.restassured.RestAssured.given;

public class CreateUser {

    public static void main(String[] args) {

        RestAssured.baseURI ="https://reqres.in";

        given().log().all()
                .header("x-api-key","reqres-free-v1")
                .header("Content-Type","application/json")
                .body("{\n" +
                        "    \"name\": \"Amol\",\n" +
                        "    \"job\": \"Test Engg\"\n" +
                        "}")
                .when().post("/api/users")
                .then().log().all().assertThat().statusCode(201);

    }
}
