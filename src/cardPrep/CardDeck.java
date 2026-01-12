package cardPrep;

import java.util.ArrayList;
import java.util.Collections;



public class CardDeck {

	ArrayList<Card> cardDeck = new ArrayList<>();

public void setUpDeck() {
		
		for (CardTemplate card : CardTemplate.values()) {

			cardDeck.add(new Card(card.getName(), card.getMark(), card.getValue()));

		}
			
	}

	public void shuffleDeck() {

		Collections.shuffle(cardDeck);
	}

	public void printTheDeck() {

		cardDeck.stream().forEach(e -> System.out.println(e.toString()));
	}

	public Card takeFirstCard() {
		cardDeck.remove(0);
		return cardDeck.stream().findFirst().get();


	}

}
