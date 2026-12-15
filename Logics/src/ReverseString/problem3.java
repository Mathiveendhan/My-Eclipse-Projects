package ReverseString;

//reverse word order
//input:Java Is Easy
//output:Easy Is Java

public class problem3 {
 public static void main(String[] args) {
   	String st="Java Is Easy";
   	String[] str=st.split(" ");
   	for(int i=str.length-1;i>=0;i--) {
   		System.out.print(str[i]+" ");
   	}
 }
}
