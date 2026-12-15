package String;

public class Substring {
	static void reverse(String s,int a,int b) {
		for(int i=a;i>=b;i--) {
			System.out.print(s.charAt(i));
		}
	}
	public static void main(String[] args) {
		String s="MethodOverloading";
//		System.out.println(s.substring(0,2));
//		System.out.println(s.substring(0,4));
//		System.out.println(s.substring(0,6));
//		System.out.println(s.substring(6,10));
//		System.out.println(s.substring(10,14));
//		System.out.println(s.substring(13));
//		System.out.println(s.substring(10));
//		System.out.println(s.substring(6));
		reverse(s,5,0);
		System.out.println(s.substring(6));
        System.out.print(s.substring(0,6));
        reverse(s,16,6);
		
		
	}
}
