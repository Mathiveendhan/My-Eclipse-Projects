package String;

import java.util.*;

public class Anagram {
	public static void main(String[] args) {
		String str1 = "cccbba";
		String str2 = "abbccc";

		int[] arr = new int[127];

//		for (int i = 0; i < str1.length(); i++) {
//			arr[str1.charAt(i)]++;
//		}
//		
//		for (int j = 0; j < str2.length(); j++) {
//			arr[str2.charAt(j)]--;
//		}
//		
//		for (int k = 0; k < 127; k++) {
//			if(arr[k]!=0) {
//				System.out.println("not anagram");
//				return;
//			}
//		}
//		System.out.println("Anagram");

		if (str1.length() != str2.length()) {
			System.out.println("not anagram");
			return;
		}

		for (int i = 0; i < str1.length(); i++) {
			arr[str1.charAt(i)]++;
			arr[str2.charAt(i)]--;
		}

		for (int i = 0; i < 127; i++) {
			if (arr[i] != 0) {
				System.out.println("not anagram");
				return;
			}
		}
		System.out.println("anagram");
	}
}
