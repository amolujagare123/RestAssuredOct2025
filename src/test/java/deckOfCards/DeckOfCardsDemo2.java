package deckOfCards;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.given;

public class DeckOfCardsDemo2 {

    public static void main(String[] args) {

        RestAssured.baseURI = "https://deckofcardsapi.com";

        String response = given().log().all().queryParam("deck_count", "1")
                //  .header("Content-Type","application/json")
                .when().get("/api/deck/new/shuffle/")
                .then().log().all().assertThat().statusCode(200)
                .extract().asString();

        JsonPath jsonPath = new JsonPath(response);

        boolean success = jsonPath.getBoolean("success");
      //  boolean success2 = jsonPath.get("success");

        String deckId = jsonPath.getString("deck_id");
        int remaining = jsonPath.getInt("remaining");
        boolean shuffled = jsonPath.getBoolean("shuffled");

        System.out.println("success="+success);
        System.out.println("deckId="+deckId);
        System.out.println("remaining="+remaining);
        System.out.println("shuffled="+shuffled);


    }

}
