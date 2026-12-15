package String;

import java.util.Iterator;

public class longest_palindrome_substring {
	static boolean ispalindrome(String str) {
		int l = 0, r = str.length() - 1;
		while (l < r) {
			if (str.charAt(l) != str.charAt(r)) {
				return false;
			}
			l++;
			r--;
		}
		return true;
	}

	public static void main(String[] args) {
		String str = "ababbad",result="";
		int max=0;
		for (int i = 0; i < str.length(); i++) {
			for (int j = i + 1; j <=str.length(); j++) {
				String temp=str.substring(i,j);
				if(ispalindrome(temp)&& max<temp.length()) {
					max=temp.length();
					result=temp;
				}
			}
		}
		System.out.println(result+" "+max);
	}
}
