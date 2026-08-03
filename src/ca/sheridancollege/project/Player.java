/**
 * SYST 17796 Project Base code.
 * Students can modify and extend to implement their game.
 * Add your name as an author and the date!
 */
package ca.sheridancollege.project;

import java.util.Scanner;

/**
 * A class that models each Player in the game. Players have an identifier, which should be unique.
 *
 * @author dancye
 * @author Paul Bonenfant Jan 2020
 */

public class Player {
    private String name;
    private Hand hand;
    private boolean isDealer;

    public Player(String name) {
        this(name, false);
    }

    public Player(String name, boolean isDealer) {
        this.name = name;
        this.isDealer = isDealer;
        this.hand = new Hand();
    }

    public String getName() {
        return name;
    }

    public Hand getHand() {
        return hand;
    }

    public boolean isDealer() {
        return isDealer;
    }

    public void hit(GroupOfCards deck) {
        Card card = deck.drawCard();
        if (card != null) {
            hand.addCard(card);
            System.out.println(name + " hits: " + card);
        }
    }

    public void stand() {
        System.out.println(name + " stands.");
    }

    public void playTurn(GroupOfCards deck) {
        playTurn(deck, new Scanner(System.in));
    }

    public void playTurn(GroupOfCards deck, Scanner scanner) {
        if (isDealer) {
            // Simple dealer logic: hit until total >= 17
            while (hand.getTotal() < 17) {
                hit(deck);
            }
            stand();
        } else {
            // Simple console-based player logic
            while (!hand.isBust()) {
                System.out.println(name + "'s hand: " + hand);
                System.out.print("Hit or stand (h/s)? ");
                String choice = scanner.nextLine().trim().toLowerCase();
                if (choice.equals("h")) {
                    hit(deck);
                } else {
                    stand();
                    break;
                }
            }
            if (hand.isBust()) {
                System.out.println(name + " busts with " + hand.getTotal());
            }
        }
    }
}