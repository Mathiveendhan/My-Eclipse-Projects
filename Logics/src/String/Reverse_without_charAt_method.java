package String;

public class Reverse_without_charAt_method {
  public static void main(String[] args) {
	  String s="java";
	  char[] ch=s.toCharArray();
	  int l=0,r=s.length()-1;
	  while(l<r) {
		  char c=ch[l];
		  ch[l]=ch[r];
		  ch[r]=c;
		  r--;
		  l++;
	  }
	  //when printing,character array will be print in string format
	  //System.out.println(ch);
	  //create string object
	  System.out.println(new String(ch));

  }
}
