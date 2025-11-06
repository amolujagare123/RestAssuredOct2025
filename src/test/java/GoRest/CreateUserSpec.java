package GoRest;

import io.restassured.RestAssured;
import io.restassured.authentication.OAuth2Scheme;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import static io.restassured.RestAssured.given;

public class CreateUserSpec {

    public static void main(String[] args) {

       /* RestAssured.baseURI = "https://gorest.co.in/";

        given().log().all()
                .auth().oauth2("8769cc34965691163d0f8f5ad427102a5bebad9a1a7b8802777b1d41cf674efd")
                .header("Content-Type","application/json")
                .body("  {\n" +
                        "        \"name\": \"Charulata Deshmukh\",\n" +
                        "        \"email\": \"charulata_deshmukh@fisher.test\",\n" +
                        "        \"gender\": \"female\",\n" +
                        "        \"status\": \"active\"\n" +
                        "    }")
                .when().post("/public/v2/users")
                .then().log().all().assertThat().statusCode(201);*/

        // step 1 : create & use RequestSpecBuilder Class object

        String token = "8769cc34965691163d0f8f5ad427102a5bebad9a1a7b8802777b1d41cf674efd";

        RequestSpecification requestSpec = new RequestSpecBuilder()
                .setBaseUri("https://gorest.co.in")
                .addHeader("Content-Type", "application/json")
                .addHeader("Authorization", "Bearer " + token)  // <-- no OAuth2Scheme
                .build();

        // step 2 : given()

        RequestSpecification request = given().log().all().spec(requestSpec).body("  {\n" +
                "        \"name\": \"Charulata Deshmukh\",\n" +
                "        \"email\": \"charulata_deshmukh@fisher.test\",\n" +
                "        \"gender\": \"female\",\n" +
                "        \"status\": \"active\"\n" +
                "    }");

        // step 3 : when()

        Response response = request.when().post("/public/v2/users");

        // step 4 : create & use ResponseSpecBuilder() Class object

        ResponseSpecification responseSpec = new ResponseSpecBuilder()
                .expectStatusCode(201)
                .build();

        // step 5 : then()
        String respStr = response.then().log().all().spec(responseSpec).extract().asString();

        System.out.println(respStr);

    }
}
