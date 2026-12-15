package Encapsulation;

class Zomato {
	private int price = 200;

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}
}

public class Mainclass6 {
	public static void main(String[] args) {
		Zomato z = new Zomato();

		System.out.println(z.getPrice());

		z.setPrice(250);

		System.out.println(z.getPrice());
	}
}
