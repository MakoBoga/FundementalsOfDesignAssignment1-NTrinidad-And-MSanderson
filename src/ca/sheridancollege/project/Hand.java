package ca.sheridancollege.project;
/**
 * Nicholas Trinidad, Matthew Sanderson
 * 04/08/2026
 */
import java.util.ArrayList;
import java.util.List;

public class Hand {
    private List<Card> cards = new ArrayList<>();

    public void addCard(Card card) {
        cards.add(card);
    }

    public List<Card> getCards() {
        return cards;
    }

    public int getTotal() {
        int total = 0;
        int aceCount = 0;

        for (Card c : cards) {
            total += c.getValue();
            if (c.getRank() == 1) {
                aceCount++;
            }
        }

        // Adjust Aces from 11 to 1 if bust
        while (total > 21 && aceCount > 0) {
            total -= 10; // turn one Ace from 11 to 1
            aceCount--;
        }

        return total;
    }

    public boolean isBust() {
        return getTotal() > 21;
    }

    public boolean hasBlackjack() {
        return cards.size() == 2 && getTotal() == 21;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Card c : cards) {
            sb.append(c.toString()).append(", ");
        }
        sb.append("Total: ").append(getTotal());
        return sb.toString();
    }
}
