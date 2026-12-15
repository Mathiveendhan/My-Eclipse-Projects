package try_catch;

public class sample5 {
	public static void main(String[] args) {
		System.out.println("Main starts");
		try {
			int x = 1 / 0;
		} catch (ArithmeticException e1) {
			System.out.println("Handled");
		}
		finally {
			System.out.println("heh,i am finally block");
		}
		System.out.println("Main ends");
	}
}
