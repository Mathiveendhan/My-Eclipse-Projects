package Encapsulation;

class Amazon {
	private int price = 15000;

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}
}

public class Mainclass3 {
	public static void main(String[] args) {
		Amazon a = new Amazon();

		System.out.println(a.getPrice());

		a.setPrice(20000);

		System.out.println(a.getPrice());
	}
}
