package cardPrep;

public class Card {

	private String name;
	private String mark;
	private int value;

	Card(String name, String mark, int value) {

		this.name = name;
		this.mark = mark;
		this.value = value;

	}

	@Override
	public String toString() {

		return String.format("%s of %s with value of %d", name, mark, value);

	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getMark() {
		return mark;
	}

	public void setMark(String mark) {
		this.mark = mark;
	}

	public int getValue() {
		return value;
	}

	public void setValue(int value) {
		this.value = value;
	}

}
