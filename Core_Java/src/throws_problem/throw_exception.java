package throws_problem;

class Bank extends Exception {
	
}

class Atm {
	static int bal = 1000;

	static void withDraw(int userAmount) throws Bank {
		if (userAmount <= bal) {
			System.out.println("Happy Transaction");
		} else {
			throw new Bank();
		}
	}
}
 
public class throw_exception {
	public static void main(String[] args) {
		try {
//			Atm.withDraw(500);
			Atm.withDraw(1500);
		} catch (Bank b) {
			System.out.println("Low Balance");
		}
	}
}
