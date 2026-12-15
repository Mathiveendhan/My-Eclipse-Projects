package ReverseString;

//reverse only aplhabets
//input:a1b2c3
//output:c1b2a3
public class problem12 {
	 public static boolean alphabet(char c) {
			return (c>=65 && c<=90)||(c>=97 && c<=122);
		 }
 public static void main(String[] args) {
	String str="a1b2c3";
	char[] ch=str.toCharArray();
	int l=0,r=ch.length-1;
	while(l<r) {
		if(alphabet(ch[l]) && alphabet(ch[r])) {
			char temp=ch[l];
			ch[l]=ch[r];
			ch[r]=temp;
			l++;
			r--;
		}else if(alphabet(ch[l])) {
			r--;
		}else {
			l++;
		}
	}
	System.out.println(new String(ch));
  }
}
