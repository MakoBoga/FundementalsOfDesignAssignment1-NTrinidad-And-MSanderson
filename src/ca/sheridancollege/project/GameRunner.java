package ca.sheridancollege.project;

/**
 * The main class that runs the BlackJack game.
 * /**
 * Nicholas Trinidad, Matthew Sanderson
 * 04/08/2026
 */
 */

public class GameRunner {
    
    public static void main(String[] args) {
        // Create a new game
        Game game = new Game("BlackJack");
        
        // Add players
        game.addPlayer(null);
        
        // Add dealer
        Player dealer = new Player("Dealer", true);
        game.getPlayers().add(dealer);
        
        // Start the game
        game.play();
    }
}
