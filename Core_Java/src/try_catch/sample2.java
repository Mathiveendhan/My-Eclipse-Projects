package try_catch;

public class sample2 {
	public static void main(String[] args) {
		System.out.println("Main starts");
		int[] arr = { 10, 20, 30, 40, 50 };
		try {
			System.out.println(arr[4]);
			//System.out.println(arr[5]);
			int x = 1 / 0;

		} catch (ArrayIndexOutOfBoundsException e1) {
			System.out.println("Handles");
		} catch (ArithmeticException e2) {
			System.out.println("Cought");
		}
		System.out.println("Main ends");
	}
}
