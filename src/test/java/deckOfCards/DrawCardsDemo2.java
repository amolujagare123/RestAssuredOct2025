package deckOfCards;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.given;

public class DrawCardsDemo2 {

    public static void main(String[] args) {

        RestAssured.baseURI = "https://deckofcardsapi.com";

        String response = given().log().all().queryParam("count", "2")
                //  .header("Content-Type","application/json")
                .when().get("/api/deck/xwp05hq1zlxx/draw/")
                .then().log().all().assertThat().statusCode(200)
                .extract().asString();

        JsonPath jsonPath = new JsonPath(response);



        // 1. count total number of cards
        int totalCards = jsonPath.getInt("cards.size()");
        System.out.println("total cards="+totalCards);


       /* 2. for card no 2 -  print the
                - value
                - suit
                - url of its svg image */

        String value = jsonPath.getString("cards[1].value");
        String suit = jsonPath.getString("cards[1].suit");
        String svgUrl =  jsonPath.getString("cards[1].images.svg");

        System.out.println("value="+value);
        System.out.println("suit="+suit);
        System.out.println("svgUrl="+svgUrl);


    }
}
