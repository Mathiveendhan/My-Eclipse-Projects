package try_catch;

public class sample3 {
	public static void main(String[] args) {
		System.out.println("Main starts");
		int[] arr = { 10, 20, 30, 40, 50 };
		try {
			// System.out.println(arr[4]);
			System.out.println(arr[5]);
			try {
				int x = 1 / 0;
			} catch (ArithmeticException e1) {
				System.out.println("Handles");
			}
		} catch (ArrayIndexOutOfBoundsException e2) {
			System.out.println("Cought");
		}
		System.out.println("Main ends");
	}

}
