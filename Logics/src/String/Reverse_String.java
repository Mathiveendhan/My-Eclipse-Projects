package String;

public class Reverse_String {
	public static void main(String[] args) {
		String s="Java";
		System.out.println("before reversal: "+s);
		String res="";
		for(int i=s.length()-1;i>=0;i--) {
			res+=s.charAt(i);
		}
		System.out.println("after reverse: "+res);
  }
}
