/**
 * SYST 17796 Project Base code.
 * Students can modify and extend to implement their game.
 * Add your name as an author and the date!
 */
package ca.sheridancollege.project;

/**
 * A class to be used as the base Card class for the project. Must be general enough to be instantiated for any Card
 * game. Students wishing to add to the code should remember to add themselves as a modifier.
 *
 * @author dancye
 */
public class Card {
    private int rank;      // 1–13 (Ace = 1, Jack = 11, Queen = 12, King = 13)
    private String suit;   // "Hearts", "Diamonds", "Clubs", "Spades"
    private int value;     // Blackjack value (Ace handled in Hand)

    public Card(int rank, String suit) {
        this.rank = rank;
        this.suit = suit;
        this.value = computeValue(rank);
    }

    private int computeValue(int rank) {
        if (rank == 1) {          // Ace
            return 11;            // default high value; Hand will adjust
        } else if (rank >= 10) {  // 10, J, Q, K
            return 10;
        } else {
            return rank;          // 2–9
        }
    }

    public int getRank() {
        return rank;
    }

    public String getSuit() {
        return suit;
    }

    public int getValue() {
        return value;
    }

    @Override
    public String toString() {
        String rankStr;
        switch (rank) {
            case 1:  rankStr = "Ace"; break;
            case 11: rankStr = "Jack"; break;
            case 12: rankStr = "Queen"; break;
            case 13: rankStr = "King"; break;
            default: rankStr = String.valueOf(rank);
        }
        return rankStr + " of " + suit;
    }
}

