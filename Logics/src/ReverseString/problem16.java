package ReverseString;

//reverse only Odd length string 
//input:Java Iss Veryy Easy
//output:Java ssI yyreV Easy 
public class problem16 {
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
	String str="Java Iss Veryy Easy";
	String[] s=str.split(" ");
	for(String st:s) {
		if(st.length()%2==1) {
			reverse(st);
		}else {
			System.out.print(st+" ");
		}
	}
}
}
