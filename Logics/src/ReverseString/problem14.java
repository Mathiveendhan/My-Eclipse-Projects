package ReverseString;

//reverse only lowercase
//input:JaVaPrOgRaM
//output:JaVgPrOaRaM
public class problem14 {
	 public static boolean Lower(char c) {
			return (c>=97 && c<=122);
		 }
 public static void main(String[] args) {
	String str="JaVaPrOgRaM";
	char[] ch=str.toCharArray();
	int l=0,r=ch.length-1;
	while(l<r) {
		if(Lower(ch[l]) && Lower(ch[r])) {
			char temp=ch[l];
			ch[l]=ch[r];
			ch[r]=temp;
			l++;
			r--;
		}else if(Lower(ch[l])) {
			r--;
		}else {
			l++;
		}
	}
	System.out.println(new String(ch));
  }
}
