package try_catch;

public class sample4 {
	public static void main(String[] args) {
		System.out.println("Main starts");
		int[] arr = { 10, 20, 30, 40, 50 };
		try {
			System.out.println(arr[4]);
			// System.out.println(arr[5]);
		} catch (ArrayIndexOutOfBoundsException e2) {
			System.out.println("Cought");

			try {
				int x = 1 / 0;
			} catch (ArithmeticException e1) {
				System.out.println("Handles");
			}

		}
		System.out.println("Main ends");
	}

}
