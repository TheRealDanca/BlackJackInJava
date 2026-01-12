package playerAndDealer;

import cardPrep.Card;
import cardPrep.CardDeck;

public class Dealer extends Actor {

	Card hiddenCard;
	int hiddenCardValue = 0;
	public Dealer() {
	}

	public Dealer(String name) {
		super(name);

	}



	@Override
	public void takeACard(CardDeck cardDeck) {
		Card kara = cardDeck.takeFirstCard();
		System.out.println("Dealer " + getName() + " got:" + kara.toString());
		addCardValue(kara.getValue());

	}

	public void secondCard(CardDeck cardDeck) {

		Card kara = cardDeck.takeFirstCard();

		hiddenCard = kara;

	}

	public void revealSecondCart() {

		addCardValue(hiddenCard.getValue());
		System.out.println(
				"Dealer " + getName() + " got " + hiddenCard + " Now he/she has card value of " + getCardValue()
						+ " .");
	}


	public void getRandomName() {

	}

	public boolean makeAChoice() {

		if (getCardValue() < 17) {

			return true;
		}

		else {

			return false;
		}
	}


}
