package deckOfCards;

import io.restassured.RestAssured;

import static io.restassured.RestAssured.given;

public class DeckOfCardsDemo1 {

    public static void main(String[] args) {

        RestAssured.baseURI = "https://deckofcardsapi.com";

        given().log().all().queryParam("deck_count","1")
              //  .header("Content-Type","application/json")
                .when().get("/api/deck/new/shuffle/")
                .then().log().all().assertThat().statusCode(200);


    }

}
