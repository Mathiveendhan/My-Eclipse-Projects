package Encapsulation;

class Uber {
	private int fare = 150;

	public int getFare() {
		return fare;
	}

	public void setFare(int fare) {
		this.fare = fare;
	}
}

public class Mainclass7 {
	public static void main(String[] args) {
		Uber u = new Uber();

		System.out.println(u.getFare());

		u.setFare(250);

		System.out.println(u.getFare());
	}
}