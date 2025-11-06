package liveHelperChat;

import io.restassured.RestAssured;
import org.testng.annotations.Test;
import pojo.ChatServerAPI;

import java.util.ArrayList;

import static io.restassured.RestAssured.given;

public class ChatServerCreateUserPOJO {

    @Test
    public void createUser()
    {
        RestAssured.baseURI = "https://demo.livehelperchat.com/site_admin/";

        ChatServerAPI chatServerAPI = new ChatServerAPI();
        chatServerAPI.setUsername("kunal");
        chatServerAPI.setPassword("kunal123");
        chatServerAPI.setName("Kunal");
        chatServerAPI.setSurname("M");
        chatServerAPI.setEmail("kunal@gmail.com");
        chatServerAPI.setChat_nickname("k1234");

        ArrayList<Integer> forDepartments = new ArrayList<>();
        forDepartments.add(1);
        forDepartments.add(2);

        chatServerAPI.setDepartments(forDepartments);

        ArrayList<Integer> forDeptRead = new ArrayList<>();
        forDeptRead.add(2);

        chatServerAPI.setDepartments_read(forDeptRead);

        ArrayList<Integer> groups = new ArrayList<>();
        groups.add(1);

        chatServerAPI.setDepartment_groups(groups);
        chatServerAPI.setUser_groups(groups);


        given().log().all()
                .auth()
                .preemptive().basic("admin","demo")
                .header("Content-Type","application/json")
                .body(chatServerAPI)
                .when().post("/restapi/user")
                .then().log().all().assertThat().statusCode(200);
    }
}
