package GoRest;

import io.restassured.RestAssured;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import javax.xml.crypto.Data;

import static io.restassured.RestAssured.given;
import static payload.GoRest.GoRestPayLoad.getCreateUserGoRESTPayload;

public class CreateUserPayloadDP {

    @Test(dataProvider = "getData")
    public void createUserRequest(String name,String email,String gender,String status) {

        RestAssured.baseURI = "https://gorest.co.in/";


        given().log().all()
                .auth().oauth2("8769cc34965691163d0f8f5ad427102a5bebad9a1a7b8802777b1d41cf674efd")
                .header("Content-Type","application/json")
                .body(getCreateUserGoRESTPayload(name,email,gender,status))
                .when().post("/public/v2/users")
                .then().log().all().assertThat().statusCode(201);

    }

    @DataProvider
    Object[][] getData()
    {
        Object[][] data = new Object[5][4];

        data[0][0] = "Rohit Sharma";
        data[0][1] = "rohit.sharma@gmail.com";
        data[0][2] = "Male";
        data[0][3] = "Active";

        data[1][0] = "Priya Nair";
        data[1][1] = "priya.nair@yahoo.com";
        data[1][2] = "Female";
        data[1][3] = "Inactive";

        data[2][0] = "Amit Patel";
        data[2][1] = "amit.patel@outlook.com";
        data[2][2] = "Male";
        data[2][3] = "Active";

        data[3][0] = "Sneha Deshmukh";
        data[3][1] = "sneha.deshmukh@gmail.com";
        data[3][2] = "Female";
        data[3][3] = "Active";

        data[4][0] = "Vikram Singh";
        data[4][1] = "vikram.singh@yahoo.in";
        data[4][2] = "Male";
        data[4][3] = "Inactive";

        return data;
    }
}
