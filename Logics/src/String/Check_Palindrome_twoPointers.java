package String;

public class Check_Palindrome_twoPointers {
	static void check(String s) {
		s=s.toUpperCase();
	    int l=0,r=s.length()-1;
	    while(l<r) {
	    	if(s.charAt(l)!=s.charAt(r)) {
	    		System.out.println("not palindrome");
	    		return;
	    	}
	    	l++;
	    	r--;
	    }
	    System.out.println("Palindrome");
	}
 public static void main(String[] args) {
	 check("Malayalam");
 }
}
