package Encapsulation;

class Blinkit {
	private int price = 100;

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}
}

public class Mainclass2 {
	public static void main(String[] args) {
		Blinkit b = new Blinkit();

		System.out.println(b.getPrice());

		b.setPrice(150);

		System.out.println(b.getPrice());
	}
}