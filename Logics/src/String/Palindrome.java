package String;

public class Palindrome {
	static void check(String s) {
		 int l=0,r=s.length()-1;
		   while(l<r) {
			   char ch1=Character.toUpperCase(s.charAt(l));
			   char ch2=Character.toUpperCase(s.charAt(r));
			   
			   if(ch1!=ch2) {
				   System.out.println("Not Palindrome");
				   return;
			   }
			   l++;
			   r--;
		   }
		   System.out.println("Palindrome");
		   return;
	}
	
  public static void main(String[] args) {
	  String s="Madam";
	  check(s);
	  
	  
	  
//	  String res="";
//	  for(int i=s.length()-1;i>=0;i--) {
//		  res+=s.charAt(i);
//	  }
//	  
//	  if(s.equalsIgnoreCase(res)) {
//		  System.out.println("Palindrome");
//	  }else {
//		  System.out.println("Not Palaindrome");
//	  }
  }
}
