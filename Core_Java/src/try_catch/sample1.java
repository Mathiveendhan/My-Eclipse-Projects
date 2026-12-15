package try_catch;

public class sample1 {
	public static void main(String[] args) {
		System.out.println("Main starts");
		try {                                      // without catch block,try block can works ,error occurs
			int x = 1 / 0;
		} catch (ArithmeticException e1) {
			System.out.println("Handled");
		}
		System.out.println("Main ends");
	}
}
