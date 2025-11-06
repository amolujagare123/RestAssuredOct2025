package GoRest;

import io.restassured.RestAssured;

import static io.restassured.RestAssured.given;

public class UpdateUser {

    public static void main(String[] args) {

        RestAssured.baseURI = "https://gorest.co.in/";

        given().log().all()
                .auth().oauth2("8769cc34965691163d0f8f5ad427102a5bebad9a1a7b8802777b1d41cf674efd")
                .header("Content-Type","application/json")
                .body("  {\n" +
                        "        \"name\": \"Charulata Deshmukh\",\n" +
                        "        \"email\": \"charulata_deshmukh@gmail.com\",\n" +
                        "        \"gender\": \"female\",\n" +
                        "        \"status\": \"active\"\n" +
                        "    }")
                .when().put("/public/v2/users/8165641")
                .then().log().all().assertThat().statusCode(200);

    }
}
