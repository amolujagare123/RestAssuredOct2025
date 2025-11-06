package deckOfCards;

import io.restassured.RestAssured;

import static io.restassured.RestAssured.given;

public class DrawCardsDemo {

    public static void main(String[] args) {

        RestAssured.baseURI = "https://deckofcardsapi.com";

        given().log().all().queryParam("count","2")
                //  .header("Content-Type","application/json")
                .when().get("/api/deck/1pt7dfia61nn/draw/")
                .then().log().all().assertThat().statusCode(200);



    }
}
