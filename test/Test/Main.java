/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Test;

import ca.sheridancollege.project.Card;
import ca.sheridancollege.project.GroupOfCards;
import ca.sheridancollege.project.Game;
import ca.sheridancollege.project.Hand;
import ca.sheridancollege.project.Player;


/**
 *
 * @author matthew
 */
public class Main {
    public static void main(String[] args) {
        Game game = new Game("Blackjack Table");

        Player dealer = new Player("Dealer", true);
        Player player1 = new Player("Player 1");

        game.addPlayer(player1);
        game.addPlayer(dealer);

        game.startGame();
    }
}