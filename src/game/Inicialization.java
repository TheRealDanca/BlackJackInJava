package game;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

import cardPrep.CardDeck;
import playerAndDealer.Dealer;
import playerAndDealer.Player;

public class Inicialization {
	Scanner sd = new Scanner(System.in);
	List<String> dealNam = List.of("Kevin", "Hayley", "Adam", "Emma", "Thomas", "Chelsea", "Daniel", "Lucas",
			"Christine");
	ArrayList<String> dealerNames = new ArrayList<String>(dealNam);

	
	public Player createAPlayer(Scanner sd) {

		System.out.println("Hello, welcome to the casino. Tell us your name so we can start you of!");
		Player play = new Player(sd.next());
		System.out.println("Welcome " + play.getName());
		System.out.println("Now, its time for old-fashioned hand of BlackJack!");
		return play;
}
	
public Dealer createADealer() {

	Collections.shuffle(dealerNames);
	Dealer deal = new Dealer(dealerNames.stream().findFirst().get());
	return deal;

}

public CardDeck createACardDeck() {

	CardDeck cardDeck = new CardDeck();
	cardDeck.setUpDeck();
	cardDeck.shuffleDeck();

	return cardDeck;
}
	
}
