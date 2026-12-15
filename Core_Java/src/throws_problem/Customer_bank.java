package throws_problem;

class Bank1 extends Exception {
	String msg;

	Bank1(String msg) {
		this.msg = msg;
	}

	public String getMsg() {
		return msg;
	}
}

class Atm1 {
	static int bal = 1000;

	static void withDraw(int userAmount) throws Bank1 {
		if (userAmount <= bal) {
			System.out.println("Happy Transaction");
		} else {
			throw new Bank1("Low Balance");
		}
	} 
}

public class Customer_bank {
	public static void main(String[] args) {
		try {
//			Atm1.withDraw(500);
			Atm1.withDraw(1500);
		} catch (Bank1 b) {
			System.out.println(b.getMsg());
		}
	}
}
