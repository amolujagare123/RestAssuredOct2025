package GoRest;

import io.restassured.RestAssured;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static io.restassured.RestAssured.given;
import static payload.GoRest.GoRestPayLoad.getCreateUserGoRESTPayload;

public class CreateUserPayloadJson {

    public static void main(String[] args) throws IOException {

        RestAssured.baseURI = "https://gorest.co.in/";

        Path path = Paths.get("json/goRestCreateUser.json");
        byte[] file = Files.readAllBytes(path);
        String body = new String(file);

        given().log().all()
                .auth().oauth2("8769cc34965691163d0f8f5ad427102a5bebad9a1a7b8802777b1d41cf674efd")
                .header("Content-Type","application/json")
                .body(body)
                .when().post("/public/v2/users")
                .then().log().all().assertThat().statusCode(201);

    }
}
