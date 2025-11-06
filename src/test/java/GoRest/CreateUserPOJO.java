package GoRest;

import io.restassured.RestAssured;
import pojo.GoRestAPI;

import static io.restassured.RestAssured.given;

public class CreateUserPOJO {

    public static void main(String[] args) {

        RestAssured.baseURI = "https://gorest.co.in/";

        GoRestAPI goRestAPI = new GoRestAPI();
        goRestAPI.setName("Sphurti");
        goRestAPI.setEmail("sp@gmail.com");
        goRestAPI.setGender("female");
        goRestAPI.setStatus("active");

        given().log().all()
                .auth().oauth2("8769cc34965691163d0f8f5ad427102a5bebad9a1a7b8802777b1d41cf674efd")
                .header("Content-Type","application/json")
                .body(goRestAPI)
                .when().post("/public/v2/users")
                .then().log().all().assertThat().statusCode(201);

    }
}
