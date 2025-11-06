package sampleAPI;

import io.restassured.RestAssured;
import pojo.SampleAPI;

import static io.restassured.RestAssured.given;

public class CreateUserPOJO {

    public static void main(String[] args) {

        RestAssured.baseURI ="https://reqres.in";

        SampleAPI sampleAPI = new SampleAPI();
        sampleAPI.setName("Rajesh");
        sampleAPI.setJob("HR");

        given().log().all()
                .header("x-api-key","reqres-free-v1")
                .header("Content-Type","application/json")
                .body(sampleAPI)
                .when().post("/api/users")
                .then().log().all().assertThat().statusCode(201);

    }
}
