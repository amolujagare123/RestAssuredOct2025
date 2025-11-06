package sampleAPI;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.given;

public class CreateUser2 {

    public static void main(String[] args) {

        RestAssured.baseURI ="https://reqres.in";

        String createUserResponse = given().log().all()
                .header("x-api-key", "reqres-free-v1")
                .header("Content-Type", "application/json")
                .body("{\n" +
                        "    \"name\": \"Amol\",\n" +
                        "    \"job\": \"Test Engg\"\n" +
                        "}")
                .when().post("/api/users")
                .then().log().all().assertThat().statusCode(201)
                .extract().asString();

        System.out.println("createUserResponse = " + createUserResponse);

        JsonPath jsonPath = new JsonPath(createUserResponse);

      //  String name = jsonPath.get("name");
        String name = jsonPath.getString("name");
        String job = jsonPath.getString("job");
        String id = jsonPath.getString("id");
        String createdAt = jsonPath.getString("createdAt");


        System.out.println("name="+name);
        System.out.println("job="+job);
        System.out.println("id="+id);
        System.out.println("createdAt="+createdAt);

    }
}
