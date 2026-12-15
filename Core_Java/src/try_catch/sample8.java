package try_catch;

public class sample8 {
	static void disp1() { // throws ArithmeticException
		int x = 1 / 0; // throw new ArithmeticException();
	}

	static void disp2() { // throws ArithmeticException
		disp1();
	}

	static void disp3() {// throws ArithmeticException
		disp2();
	}

	public static void main(String[] args) {// throws ArithmeticException
		System.out.println("Main start");

		try {
			disp3();
		} catch (ArithmeticException e1) { // the //throws ArithmeticException object created in line10,get stored in
											// e1(reference variable)
			e1.printStackTrace();
			System.out.println("Handled");
		}
		System.out.println("Main ends");
	}
}
