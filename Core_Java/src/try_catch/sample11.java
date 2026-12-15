package try_catch;

public class sample11 {
	public static void main(String[] args) {
		System.out.println("Main starts");
		try {
			int x = 1 / 0;
		}
		catch(ArithmeticException | ArrayIndexOutOfBoundsException e1) {                  
			System.out.println("hnandled");                
		}

		System.out.println("Main ends");
	}
}
