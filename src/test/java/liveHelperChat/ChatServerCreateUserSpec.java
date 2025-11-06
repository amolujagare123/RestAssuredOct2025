package liveHelperChat;

import io.restassured.RestAssured;
import io.restassured.authentication.PreemptiveBasicAuthScheme;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class ChatServerCreateUserSpec {

    @Test
    public void createUser()
    {
        /*RestAssured.baseURI = "https://demo.livehelperchat.com/site_admin/";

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
                .then().log().all().assertThat().statusCode(200);*/

        // step 1 : RequestSpecBuilder() object

        PreemptiveBasicAuthScheme auth = new PreemptiveBasicAuthScheme();
        auth.setUserName("admin");
        auth.setPassword("demo");

        RequestSpecification requestSpec = new RequestSpecBuilder()
                .setBaseUri("https://demo.livehelperchat.com/site_admin/")
                .setAuth(auth)
                .addHeader("Content-Type", "application/json")
                .build();

        // step 2 : given()

        RequestSpecification request = given().log().all().spec(requestSpec)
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
                                    "}");

        // step 3 : when()
        Response response = request.when().post("/restapi/user");

        // step 4 : ResponseSpecification object

        ResponseSpecification respSpec = new ResponseSpecBuilder()
                .expectStatusCode(200).build();

        // step 5 : then()

        String respStr = response.then().log().all().spec(respSpec).extract().asString();

        System.out.println(respStr);


    }
}
