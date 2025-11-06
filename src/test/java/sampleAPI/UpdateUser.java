package sampleAPI;

import io.restassured.RestAssured;

import static io.restassured.RestAssured.given;

public class UpdateUser {

    public static void main(String[] args) {

        RestAssured.baseURI ="https://reqres.in";

        given().log().all()
                .header("x-api-key","reqres-free-v1")
                .header("Content-Type","application/json")
                .body("{\n" +
                        "    \"name\": \"Amol2\",\n" +
                        "    \"job\": \"Test Engg\"\n" +
                        "}")
                .when().put("/api/users/2")
                .then().log().all().assertThat().statusCode(201);

    }
}
