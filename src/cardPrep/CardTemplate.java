package cardPrep;

public enum CardTemplate {
	C0("Ace", "Hearts", 11), C1("Ace", "Tiles", 11), C2("Ace", "Pikes", 11), C3("Ace", "Clovers", 11),
	C4("Two", "Hearts", 2), C5("Two", "Tiles", 2), C6("Two", "Pikes", 2), C7("Two", "Clovers", 2),
	C8("Three", "Hearts", 3), C9("Three", "Tiles", 3), C10("Three", "Pikes", 3), C11("Three", "Clovers", 3),
	C12("Four", "Hearts", 4), C13("Four", "Tiles", 4), C14("Four", "Pikes", 4), C15("Four", "Clovers", 4),
	C16("Five", "Hearts", 5), C17("Five", "Tiles", 5), C18("Five", "Pikes", 5), C19("Five", "Clovers", 5),
	C20("Six", "Hearts", 6), C21("Six", "Tiles", 6), C22("Six", "Pikes", 6), C23("Six", "Clovers", 6),
	C24("Seven", "Hearts", 7), C25("Seven", "Tiles", 7), C26("Seven", "Pikes", 7), C27("Seven", "Clovers", 7),
	C28("Eight", "Hearts", 8), C29("Eight", "Tiles", 8), C30("Eight", "Pikes", 8), C31("Eight", "Clovers", 8),
	C32("Nine", "Hearts", 9), C33("Nine", "Tiles", 9), C34("Nine", "Pikes", 9), C35("Nine", "Clovers", 9),
	C36("Ten", "Hearts", 10), C37("Ten", "Tiles", 10), C38("Ten", "Pikes", 10), C39("Ten", "Clovers", 10),
	C40("Jack", "Hearts", 10), C41("Jack", "Tiles", 10), C42("Jack", "Pikes", 10), C43("Jack", "Clovers", 10),
	C44("Queen", "Hearts", 10), C45("Queen", "Tiles", 10), C46("Queen", "Pikes", 10), C47("Queen", "Clovers", 10),
	C48("King", "Hearts", 10), C49("King", "Tiles", 10), C50("King", "Pikes", 10), C51("King", "Clovers", 10);

	String name;
	String mark;
	int value;

	CardTemplate(String name, String mark, int value) {

		this.mark = mark;
		this.name = name;
		this.value = value;

	}

	public String getName() {
		return name;
	}

	public String getMark() {
		return mark;
	}

	public int getValue() {
		return value;
	}

}
