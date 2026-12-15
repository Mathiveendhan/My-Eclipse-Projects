package try_catch;

public class sample9 {
	public static void main(String[] args) {
		System.out.println("Main starts");
		try {
			int x = 1 / 0;
		}
		catch(ArithmeticException e1) {                  //see sample10 program
			System.out.println("hnandled");                
		}
		catch(Exception e2) {
			System.out.println("cought");
		}
		System.out.println("Main ends");
	}
}
