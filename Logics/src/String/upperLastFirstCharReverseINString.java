package String;

public class upperLastFirstCharReverseINString {
	 public static void main(String[] args) {
		String s="hi hello how are you";
		String[] st=s.split(" ");
		for(int i=0;i<st.length;i++) {
			char f=(char)(st[i].charAt(0)-32);
			char l=(char)(st[i].charAt(st[i].length()-1)-32);
			System.out.print(l+st[i].substring(1,st[i].length()-1)+f+" ");
		}
	}

}
