package sampleAPI;

import POJOResponse.SampleAPIResponsePOJO;
import io.restassured.RestAssured;

import static io.restassured.RestAssured.given;

public class CreateUserRespPojo {

    public static void main(String[] args) {

        RestAssured.baseURI ="https://reqres.in";

        SampleAPIResponsePOJO resp = given().log().all()
                .header("x-api-key", "reqres-free-v1")
                .header("Content-Type", "application/json")
                .body("{\n" +
                        "    \"name\": \"Amol\",\n" +
                        "    \"job\": \"Test Engg\"\n" +
                        "}")
                .when().post("/api/users")
                .then().log().all().assertThat().statusCode(201)
                .extract().as(SampleAPIResponsePOJO.class);

        System.out.println("Name="+resp.getName());
        System.out.println("Job="+resp.getJob());
        System.out.println("ID="+resp.getId());
        System.out.println("Created AT="+resp.getCreatedAt());

    }
}
