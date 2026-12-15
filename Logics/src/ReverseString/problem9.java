package ReverseString;

//reverse a string recursively
//input:java
//output:avaj

public class problem9 {
	static void call(int idx,String str) {
		if(idx<0) {
			return;
		}
		System.out.print(str.charAt(idx));
		call(idx-1,str);
	}
 public static void main(String[] args) {
	String str="java";
	call(str.length()-1,str);
 }
}
