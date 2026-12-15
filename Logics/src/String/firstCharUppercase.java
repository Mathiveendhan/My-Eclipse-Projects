package String;

public class firstCharUppercase {
 public static void main(String[] args) {
	String s="hi hello how are you";
	String[] st=s.split(" ");
	for(String a:st) {
		char f=(char)(a.charAt(0)-32);
		System.out.print(f+a.substring(1)+" ");
	}
}
}
