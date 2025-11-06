package deckOfCards;

import POJOResponse.DrawCards.DrawCardsPOJO;
import io.restassured.RestAssured;

import static io.restassured.RestAssured.given;

public class DrawCardsDemoRespPojo {

    public static void main(String[] args) {

        RestAssured.baseURI = "https://deckofcardsapi.com";

        DrawCardsPOJO resp = given().log().all().queryParam("count", "2")
                //  .header("Content-Type","application/json")
                .when().get("/api/deck/1pt7dfia61nn/draw/")
                .then().log().all().assertThat().statusCode(200)
                .extract().as(DrawCardsPOJO.class);


        // print svg path of second card image

        System.out.println(resp.getCards().get(1).getImages().getSvg());



    }
}
