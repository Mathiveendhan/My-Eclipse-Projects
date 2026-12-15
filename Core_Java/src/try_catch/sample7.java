package try_catch;

public class sample7 {
	static void disp1() { // throws ArithmeticException
		
		int x = 1 / 0; // throw new ArithmeticException();
	}

	static void disp2() { // throws ArithmeticException
		disp1();
	}

	static void disp3() {// throws ArithmeticException
		disp2();
	}

	public static void main(String[] args) {// throws ArithmeticException,there is no handlers,so throws ArithmeticException to JVM,then the stack get destroyed
		System.out.println("Main start");
		disp3();
		System.out.println("Main ends");
	}
}
