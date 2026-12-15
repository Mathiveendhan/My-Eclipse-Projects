package String;

public class palindromeINSentence {
	static String pali(String s) {
		char[] ch=s.toCharArray();
		int i=0,j=ch.length-1;
		while(i<j) {
			if(ch[i]!=ch[j]) {
				return "";
			}
			i++;
			j--;
		}
		return s;
	}
	public static void main(String[] args) {
		String str="my mom knows malayalam";
		String[] s1=str.split(" ");
		for(int i=0;i<s1.length;i++) {
			
			String res= pali(s1[i]);
			if(!res.equals(" ")) {
				System.out.print((res+" "));
			}
		}
	}
}
