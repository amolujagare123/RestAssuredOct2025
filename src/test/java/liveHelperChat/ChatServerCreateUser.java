package liveHelperChat;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class ChatServerCreateUser {

    @Test
    public void createUser()
    {
        RestAssured.baseURI = "https://demo.livehelperchat.com/site_admin/";

        given().log().all()
                .auth()
                .preemptive().basic("admin","demo")
                .header("Content-Type","application/json")
                .body("{\n" +
                        "  \"username\": \"amol\",\n" +
                        "  \"password\": \"amol1234\",\n" +
                        "  \"email\": \"amol@example.org\",\n" +
                        "  \"name\": \"amol\",\n" +
                        "  \"surname\": \"ujagare\",\n" +
                        "  \"chat_nickname\": \"a1234\",\n" +
                        "  \"departments\": [\n" +
                        "    1,\n" +
                        "    2\n" +
                        "  ],\n" +
                        "  \"departments_read\": [\n" +
                        "    2\n" +
                        "  ],\n" +
                        "  \"department_groups\": [\n" +
                        "    1\n" +
                        "  ],\n" +
                        "  \"user_groups\": [\n" +
                        "    1\n" +
                        "  ]\n" +
                        "}")
                .when().post("/restapi/user")
                .then().log().all().assertThat().statusCode(200);
    }
}
