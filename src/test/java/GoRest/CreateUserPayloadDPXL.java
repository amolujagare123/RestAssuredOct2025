package GoRest;

import io.restassured.RestAssured;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import static io.restassured.RestAssured.given;
import static payload.GoRest.GoRestPayLoad.getCreateUserGoRESTPayload;

public class CreateUserPayloadDPXL {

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
    Object[][] getData() throws IOException {
        // 1. read the file
        FileInputStream fis = new FileInputStream("Data/data.xlsx");

        // 2. create the object of workbook & pass this file object to it
        XSSFWorkbook workbook = new XSSFWorkbook(fis);

        // 3. Get the sheet
        XSSFSheet sheet = workbook.getSheet("Sheet1");

        // 4. count active rows
        int rowCount = sheet.getPhysicalNumberOfRows();

        // 5. count the columns
        int colCount = sheet.getRow(0).getLastCellNum();


        Object[][] data = new Object[rowCount-1][colCount];

        for(int i=0;i<rowCount-1;i++)
        {
            XSSFRow row = sheet.getRow(i+1);

           /* data[i][0] = row.getCell(0).toString();
            data[i][1] = row.getCell(1).toString();
            data[i][2] = row.getCell(2).toString();
            data[i][3] = row.getCell(3).toString();*/

            for(int j=0;j<colCount;j++) {

                XSSFCell cell = row.getCell(j);
                cell.setCellType(CellType.STRING);
                data[i][j] = cell.toString();

            }
        }



        return data;
    }
}
