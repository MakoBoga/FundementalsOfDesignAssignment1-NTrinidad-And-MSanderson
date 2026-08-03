/**
 * SYST 17796 Project Base code.
 * Students can modify and extend to implement their game.
 * Add your name as an author and the date!
 */
package ca.sheridancollege.project;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A concrete class that represents any grouping of cards for a Game. HINT, you might want to subclass this more than
 * once. The group of cards has a maximum size attribute which is flexible for reuse.
 *
 * @author dancye
 * @author Paul Bonenfant Jan 2020
 */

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