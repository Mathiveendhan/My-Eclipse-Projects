package ReverseString;


//reverse alternate words
//input:Java Is Very Easy
//output:avaJ Is yerV Easy

public class problem6 {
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
	String st="Java Is Very Easy";
	String[] s=st.split(" ");
	for(int i=0;i<s.length;i++) {
		if(i%2==0) {
			reverse(s[i]);
		}else {
			System.out.print(s[i]+" ");
		}
	}
	
}
}
