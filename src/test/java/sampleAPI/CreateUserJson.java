package sampleAPI;

import io.restassured.RestAssured;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static io.restassured.RestAssured.given;

public class CreateUserJson {

    public static void main(String[] args) throws IOException {

        RestAssured.baseURI ="https://reqres.in";

        Path path = Paths.get("json/smpleCreateUser.json");
        byte[] byteFile = Files.readAllBytes(path);
        String body = new String(byteFile);

        given().log().all()
                .header("x-api-key","reqres-free-v1")
                .header("Content-Type","application/json")
                .body(body)
                .when().post("/api/users")
                .then().log().all().assertThat().statusCode(201);

    }
}
