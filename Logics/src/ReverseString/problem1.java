package ReverseString;

//Reverse a string
//input:java
//output:avaj

public class problem1 {
 public static void main(String[] args) {
   String s="java";
//   String ans="";
   
//   for(int i=s.length()-1;i>=0;i--) {
//	   ans+=s.charAt(i);
//   }
//   System.out.println(ans);
   
   char[] ch=s.toCharArray();
   int l=0,r=s.length()-1;
   while(l<r) {
	   char c=ch[l];
	   ch[l]=ch[r];
	   ch[r]=c;
	   l++;
	   r--;
   }
   System.out.println(new String(ch));
 }
}
