package game;

import java.util.Scanner;

import cardPrep.CardDeck;
import playerAndDealer.Dealer;
import playerAndDealer.Player;

public class Game {

	private boolean playerReaction;
	Scanner sd = new Scanner(System.in);
	private String playerResponse;
	private boolean playNext;

	public void playGame(Player play, Dealer deal, CardDeck cardDeck) {

		
		System.out.println("Dealer " + deal.getName() + " will give you two cards.");
		play.resetValues();
		deal.resetValues();

		play.takeACard(cardDeck);
		System.out.println();
		play.takeACard(cardDeck);
		System.out.println();
		deal.takeACard(cardDeck);
		deal.secondCard(cardDeck);


		playerDecision(play, sd, deal);
		playerTurn(play, cardDeck);

		deal.revealSecondCart();

		while (play.getCardValue() < 21 && deal.getCardValue() < 21) {
			playerDecision(play, sd, deal);
			playerTurn(play, cardDeck);
			dealerTurn(deal, cardDeck);
			endGame(deal, play, cardDeck);
		}

		winCondition(play, deal, sd, cardDeck);
	}
	
	private void nextGame(Player play, Dealer deal, CardDeck cardDeck) {
		
		if(playNext == true) {
			playGame(play, deal, cardDeck);
			
		}

	}

	private void playerTurn(Player play, CardDeck cardDeck) {

		if (playerReaction == true) {

			play.takeACard(cardDeck);
		}

	}

	private void dealerTurn(Dealer deal, CardDeck cardDeck) {

		if (deal.makeAChoice() == true) {

			deal.takeACard(cardDeck);
		}

	}

	private void endGame(Dealer deal, Player play, CardDeck cardDeck) {

		if (deal.makeAChoice() == false && playerReaction == false) {
			winCondition(play, deal, sd, cardDeck);

		}

	}


	private void winCondition(Player play, Dealer deal, Scanner sd, CardDeck cardDeck) {
		int playerValue = play.getCardValue();
		int dealerValue = deal.getCardValue();

		if (playerValue > dealerValue && playerValue < 22) {

			System.out.println("Congratulation! You won!");
			playNext(sd);
			nextGame(play, deal, cardDeck);
		}

		else if (dealerValue > 21) {

			System.out.println("Congratulation! You won!");
			playNext(sd);
			nextGame(play, deal, cardDeck);

		}

		else if (playerValue < dealerValue || playerValue > 22) {

			System.out.println("You lost. Better luck next time.");
			playNext(sd);
			nextGame(play, deal, cardDeck);
		}
	}

	public void playerPlays(Player play, CardDeck cardDeck) {

		play.takeACard(cardDeck);
		playerReaction = false;

	}

	public void playerDecision(Player play, Scanner sd, Dealer deal) {

		System.out.println("Value of your cards is: " + play.getCardValue());
		System.out.println(deal.getName() + "'s card value is: " + deal.getCardValue());
		System.out.println();
		System.out.println("Do you wish to Hit or Stand?");
		
		playerResponse = sd.next();
		if (playerResponse.equals("Hit")) {
			playerReaction = true;
			
		
			
		}
		

		else if (playerResponse.equals("Stand")) {
			playerReaction = false;

		}
		
		
		else {
			
			while (!playerResponse.equals("Hit") && !playerResponse.equals("Stand")) {

				System.out.println("Do you wish to Hit or Stand?");
				playerResponse = sd.next();

			}

			if (playerResponse.equals("Hit")) {
				playerReaction = true;

			
			}

			else if (playerResponse.equals("Stand")) {

				playerReaction = false;

			}

			else {

				throw new IllegalArgumentException("Error at player decisions");
			}
		}
		

	}

	public void playNext(Scanner sd) {

		System.out.println("Do you want to play next round? Yes or No?");
		playerResponse = sd.next();

		switch (playerResponse) {

		case "Yes":
			 playNext = true;
			 break;
			 
		case "No":
			playNext = false;
			break;
		default:
			while (!playerResponse.equals("Yes") && !playerResponse.equals("No")) {
				System.out.println("Yes or No?");
				playerResponse = sd.next();

			}

			switch (playerResponse) {

			case "Yes":
				playNext = true;
				break;

			case "No":
				playNext = false;
				break;

		}
	}
}

}
