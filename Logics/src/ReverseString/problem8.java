package ReverseString;

//reverse character except spaces
//input:ab cd ef
//output:ef dc ba
public class problem8 {
 public static void main(String[] args) {
	String str="ab cd ef";
	for(int i=str.length()-1;i>=0;i--) {
    	System.out.print(str.charAt(i));
    }
}
}
