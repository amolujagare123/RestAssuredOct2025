package JobPortal;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class CreateJob {

    @Test
    public void createJob()
    {
        RestAssured.baseURI ="http://localhost:9897/";

        given().log().all()
                .header("Content-Type","application/json")
                .body("{\n" +
                        "  \"experience\": [\n" +
                        "    \"5 years in software testing and automation\",\n" +
                        "    \"2 years in REST API testing using Postman and Karate\",\n" +
                        "    \"1 year experience in CI/CD pipelines with Jenkins\"\n" +
                        "  ],\n" +
                        "  \"jobDescription\": \"Responsible for designing, developing, and maintaining automation frameworks using Selenium, TestNG, and Java. Collaborate with developers and product teams to ensure quality and timely releases.\",\n" +
                        "  \"jobId\": 1023,\n" +
                        "  \"jobTitle\": \"Senior Automation Test Engineer\",\n" +
                        "  \"project\": [\n" +
                        "    {\n" +
                        "      \"projectName\": \"Customer Portal Automation\",\n" +
                        "      \"technology\": [\n" +
                        "        \"Selenium WebDriver\",\n" +
                        "        \"Java\",\n" +
                        "        \"TestNG\",\n" +
                        "        \"Maven\",\n" +
                        "        \"Jenkins\"\n" +
                        "      ]\n" +
                        "    },\n" +
                        "    {\n" +
                        "      \"projectName\": \"API Regression Suite\",\n" +
                        "      \"technology\": [\n" +
                        "        \"Postman\",\n" +
                        "        \"Karate Framework\",\n" +
                        "        \"Rest Assured\",\n" +
                        "        \"GitHub Actions\"\n" +
                        "      ]\n" +
                        "    }\n" +
                        "  ]\n" +
                        "}\n")
                .when().post("/normal/webapi/add")
                .then().log().all().assertThat().statusCode(200);

    }

}
