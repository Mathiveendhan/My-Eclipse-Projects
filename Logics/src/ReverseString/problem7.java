package ReverseString;

//reverse entire sentence without changing space
//input:I Love Java
//output:avaJ evoL I

public class problem7 {
 public static void main(String[] args) {
    String str="I Love Java";
    for(int i=str.length()-1;i>=0;i--) {
    	System.out.print(str.charAt(i));
    }
 }
}
