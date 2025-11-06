package POJOResponse.DrawCards;

import java.util.ArrayList;

public class DrawCardsPOJO {

    String success;
    boolean deck_id;
    int remaining;
    ArrayList<Cards> cards;

    public String getSuccess() {
        return success;
    }

    public void setSuccess(String success) {
        this.success = success;
    }

    public boolean isDeck_id() {
        return deck_id;
    }

    public void setDeck_id(boolean deck_id) {
        this.deck_id = deck_id;
    }

    public int getRemaining() {
        return remaining;
    }

    public void setRemaining(int remaining) {
        this.remaining = remaining;
    }

    public ArrayList<Cards> getCards() {
        return cards;
    }

    public void setCards(ArrayList<Cards> cards) {
        this.cards = cards;
    }
}
