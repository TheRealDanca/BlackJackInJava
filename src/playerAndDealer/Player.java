package playerAndDealer;

import cardPrep.Card;
import cardPrep.CardDeck;

public class Player extends Actor {

	public Player() {
	}

	public Player(String name) {
		super(name);

	}



	@Override
	public void takeACard(CardDeck cardDeck) {
		Card kara = cardDeck.takeFirstCard();
		System.out.println("Player: " + getName() + " got:" + kara.toString());
		addCardValue(kara.getValue());
		System.out.println("Your card value is: " + getCardValue());

	}

}
