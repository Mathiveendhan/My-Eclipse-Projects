package ReverseString;


//reverse each word in a sentence
//input:Java Is Easy
//output:avaJ sI ysaE


public class problem2 {
	static void reverse(String s) {
		char[] ch=s.toCharArray();
		   int l=0,r=s.length()-1;
		   while(l<r) {
			   char c=ch[l];
			   ch[l]=ch[r];
			   ch[r]=c;
			   l++;
			   r--;
		   }
		   System.out.print(new String(ch)+" ");
	}
 public static void main(String[] args) {
	String s="Java Is Easy";
	String[] str=s.split(" ");
	for(int i=str.length-1;i>=0;i--) {
		reverse(str[i]);
	}
	
}
}
