package ReverseString;


//reverse last word
//input:Java Is Easy
//output:Java Is ysaE

public class problem5 {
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
	String st="Java Is Easy";
	String[] s=st.split(" ");
	for(int i=0;i<s.length;i++) {
		if(i==s.length-1) {
			reverse(s[i]);
		}else {
			System.out.print(s[i]+" ");
		}
	}
	
}
}
