package cardPrep;

public class EnumGen {

	String[] names = { "Ace", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten", "Jack", "Queen",
			"King" };
	String[] marks = { "Hearts", "Tiles", "Pikes", "Clovers" };
	int[] values = { 11, 2, 3, 4, 5, 6, 7, 8, 9, 10, 10, 10, 10, 10 };

	public void printEnumsSoIcanLiveInPeace() {
		
		for (int i = 0; i < 52; i++) {
			
			System.out.print("C" + i + "(" + "\"" + names[i / 4] + "\"" + "," + "\"" + marks[i % 4] + "\"" + ","
					+ values[i / 4] + ")" + ",");
			
		}
		
	}

}
