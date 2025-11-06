package JobPortal;

import io.restassured.RestAssured;
import org.testng.annotations.Test;
import pojo.JobPortalPOJO;
import pojo.Project;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static io.restassured.RestAssured.given;

public class CreateJobPOJO {

    @Test
    public void createJob()
    {
        RestAssured.baseURI ="http://localhost:9897/";

        JobPortalPOJO jobPortalPOJO = new JobPortalPOJO();

        ArrayList<String> forExperience = new ArrayList<>();
        forExperience.add("5 years in software testing");
        forExperience.add("2 years in REST API testing");
        jobPortalPOJO.setExperience(forExperience);

        jobPortalPOJO.setJobDescription("Responsible for designing, developing");

        jobPortalPOJO.setJobId(7878);
        jobPortalPOJO.setJobTitle("Automation Test Engineer");

        Project project1 = new Project();
        project1.setProjectName("Customer Portal");

        ArrayList<String> forTechnology = new ArrayList<>();
        forTechnology.add("java");
        forTechnology.add("my sql");

        project1.setTechnology(forTechnology);


        Project project2 = new Project();
        project2.setProjectName("Consumer Portal 2");

        ArrayList<String> forTechnology2 = new ArrayList<>();
        forTechnology2.add(".net");
        forTechnology2.add("my sql");

        project2.setTechnology(forTechnology2);


        ArrayList<Project> projects = new ArrayList<>();
        projects.add(project1);
        projects.add(project2);

        jobPortalPOJO.setProjects( projects);


      /*  ArrayList<Project> projects = (ArrayList<Project>) Arrays.asList(project1, project2);
        jobPortalPOJO.setProjects( projects);*/



        given().log().all()
                .header("Content-Type","application/json")
                .body(jobPortalPOJO)
                .when().post("/normal/webapi/add")
                .then().log().all().assertThat().statusCode(201);

    }

}
