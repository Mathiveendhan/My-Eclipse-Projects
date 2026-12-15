package ReverseString;

//reverse only uppercase
//input:JaVaPrOgRaM
//output:MaRaOrPgVaJ
public class problem13 {
	 public static boolean Upper(char c) {
			return (c>=65 && c<=90);
		 }
 public static void main(String[] args) {
	String str="JaVaPrOgRaM";
	char[] ch=str.toCharArray();
	int l=0,r=ch.length-1;
	while(l<r) {
		if(Upper(ch[l]) && Upper(ch[r])) {
			char temp=ch[l];
			ch[l]=ch[r];
			ch[r]=temp;
			l++;
			r--;
		}else if(Upper(ch[l])) {
			r--;
		}else {
			l++;
		}
	}
	System.out.println(new String(ch));
  }
}
