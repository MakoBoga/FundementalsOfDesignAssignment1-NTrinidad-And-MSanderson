/**
 * SYST 17796 Project Base code.
 * Students can modify and extend to implement their game.
 * Add your name as an author and the date!
 */
package ca.sheridancollege.project;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * The class that models your game. You should create a more specific child of this class and instantiate the methods
 * given.
 *
 * @author dancye
 * @author Paul Bonenfant Jan 2020
 */

public class Game extends BlackJack {
    private List<Player> players;
    private GroupOfCards deck;
    private int roundNumber;
    private Scanner scanner;

    public Game(String name) {
        super(name);
        this.players = new ArrayList<>();
        this.deck = new GroupOfCards(52);
        this.roundNumber = 1;
        this.scanner = new Scanner(System.in);
    }

    public void addPlayer(Player player) {
        System.out.println("How Many Players?");
        int numPlayers = scanner.nextInt();
        scanner.nextLine(); // Consume the newline
        if (numPlayers < 1) {
            System.out.println("At least one player is required.");
            return;
        }
        for (int i = 0; i < numPlayers; i++) {
            Player newPlayer = new Player("Player " + (i + 1));
            players.add(newPlayer);
        }
    }

    @Override
    public void play() {
        if (players.size() < 2) {
            System.out.println("Need at least one player and one dealer.");
            return;
        }
        System.out.println("Starting Blackjack game...");
        playRound();
    }

    public void dealInitialCards() {
        // Each player gets 2 cards
        for (int i = 0; i < 2; i++) {
            for (Player p : players) {
                p.getHand().addCard(deck.drawCard());
            }
        }
    }

    public void playRound() {
        System.out.println("Round " + roundNumber);
        dealInitialCards();

        // Show initial hands
        for (Player p : players) {
            System.out.println(p.getName() + " initial hand: " + p.getHand());
        }

        // Check for immediate blackjack
        for (Player p : players) {
            if (!p.isDealer() && p.getHand().hasBlackjack()) {
                System.out.println(p.getName() + " has Blackjack!");
            }
        }

        // Each non-dealer plays
        for (Player p : players) {
            if (!p.isDealer()) {
                p.playTurn(deck, scanner);
            }
        }

        // Dealer plays
        Player dealer = getDealer();
        if (dealer != null) {
            System.out.println("Dealer's turn...");
            dealer.playTurn(deck, scanner);
        }

        declareWinner();
        roundNumber++;
    }

    private Player getDealer() {
        for (Player p : players) {
            if (p.isDealer()) {
                return p;
            }
        }
        return null;
    }

    @Override
    public void declareWinner() {
        Player dealer = getDealer();
        int dealerTotal = dealer != null ? dealer.getHand().getTotal() : 0;
        boolean dealerBust = dealer != null && dealer.getHand().isBust();

        System.out.println("Dealer's hand: " + (dealer != null ? dealer.getHand() : "None"));

        for (Player p : players) {
            if (p.isDealer()) continue;

            int playerTotal = p.getHand().getTotal();
            boolean playerBust = p.getHand().isBust();

            System.out.print(p.getName() + " (" + playerTotal + "): ");

            if (playerBust) {
                System.out.println("Bust — loses.");
            } else if (dealerBust) {
                System.out.println("Dealer busts — " + p.getName() + " wins.");
            } else if (p.getHand().hasBlackjack() && !dealer.getHand().hasBlackjack()) {
                System.out.println("Blackjack — wins!");
            } else if (dealer.getHand().hasBlackjack() && !p.getHand().hasBlackjack()) {
                System.out.println("Dealer has Blackjack — loses.");
            } else if (playerTotal > dealerTotal) {
                System.out.println("Wins.");
            } else if (playerTotal < dealerTotal) {
                System.out.println("Loses.");
            } else {
                System.out.println("Push (tie).");
            }
        }
    }

    public ArrayList<Player> getPlayers() {
        return (ArrayList<Player>) players;
    }
}