public class Card {
    private String suit;
    private String rank;


    public Card() {
        this.suit = suit;
        this.rank = rank;

    }

    public String getSuit() {
        return suit;
    }

    public String getRank() {
        return rank;
    }
    public String toString() {
        return rank + suit;
    }
}
