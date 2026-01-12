package game;

import java.util.Scanner;

import cardPrep.CardDeck;
import playerAndDealer.Dealer;
import playerAndDealer.Player;

public class Main {
public static void main(String[] args) {
	Scanner sd = new Scanner(System.in);
	Game game = new Game();
	Inicialization ini = new Inicialization();
	
	Dealer deal = ini.createADealer();
	Player play = ini.createAPlayer(sd);
	CardDeck cardDeck = ini.createACardDeck();

	game.playGame(play, deal, cardDeck);


}
}
