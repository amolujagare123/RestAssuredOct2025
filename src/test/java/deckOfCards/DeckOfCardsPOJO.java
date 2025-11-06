package deckOfCards;

import POJOResponse.DeckOfCardsRespPOJO;
import io.restassured.RestAssured;

import static io.restassured.RestAssured.given;

public class DeckOfCardsPOJO {

    public static void main(String[] args) {

        RestAssured.baseURI = "https://deckofcardsapi.com";

        DeckOfCardsRespPOJO resp = given().log().all().queryParam("deck_count", "1")
                //  .header("Content-Type","application/json")
                .when().get("/api/deck/new/shuffle/")
                .then().log().all().assertThat().statusCode(200)
                .extract().as(DeckOfCardsRespPOJO.class);

        System.out.println("Success="+resp.isSuccess());
        System.out.println("Deck Id="+resp.getDeck_id());
        System.out.println("Shuffled="+resp.isShuffled());
        System.out.println("Remaining="+resp.getRemaining());


    }

}
