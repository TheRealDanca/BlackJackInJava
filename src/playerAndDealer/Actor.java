package playerAndDealer;

import cardPrep.CardDeck;

public abstract class Actor {

	private int cardValue = 0;
	private String name;

	Actor() {

		this.name = "";

	}

	Actor(String name) {

		this.name = name;

	}

	public void addCardValue(int adder) {

		cardValue += adder;

	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getCardValue() {
		return cardValue;
	}

	public void setCardValue(int cardValue) {
		this.cardValue = cardValue;
	}


	abstract void takeACard(CardDeck cardDeck);

	public void resetValues() {

		cardValue = 0;
	}

}
