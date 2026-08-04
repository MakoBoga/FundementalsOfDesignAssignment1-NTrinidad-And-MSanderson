/**
 * Nicholas Trinidad, Matthew Sanderson
 * 04/08/2026
 */
package ca.sheridancollege.project;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GroupOfCards {
    private int size;
    private List<Card> cards;

    public GroupOfCards(int size) {
        this.size = size;
        this.cards = new ArrayList<>();
        initStandardDeck();
        shuffle();
    }

    private void initStandardDeck() {
        String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};
        // Standard 52-card deck
        for (String suit : suits) {
            for (int rank = 1; rank <= 13; rank++) {
                cards.add(new Card(rank, suit));
            }
        }
        this.size = cards.size();
    }

    public void shuffle() {
        Collections.shuffle(cards);
    }

    public Card drawCard() {
        if (cards.isEmpty()) {
            return null;
        }
        Card c = cards.remove(0);
        size = cards.size();
        return c;
    }

    public int getSize() {
        return size;
    }
}