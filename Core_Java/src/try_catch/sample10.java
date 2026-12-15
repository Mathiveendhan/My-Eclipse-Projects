package try_catch;

public class sample10 {
	public static void main(String[] args) {
		System.out.println("Main starts");
		try {
			int x = 1 / 0;
		}
		catch(Exception e1) {                  
			System.out.println("hnandled");                
		}
//		catch(ArithmeticException e2) {   // throws compile time error
//			System.out.println("cought");
//		}
		System.out.println("Main ends");
	}
}
