package String;

import java.util.*;

public class lengthOfTheLongestSubstringWithoutRepeatation {
	public static void main(String[] args) {
		String str = "abbabcd";
		Set<Character> set = new HashSet<>();
		int i = 0, j = 0, max = 0;
		while (i < str.length()) {
			if (!set.contains(str.charAt(i))) {
				set.add(str.charAt(i));
				max = Math.max(max, set.size());
				i++;
			} else {
				set.remove(str.charAt(j));
				j++;
			}
		}
		System.out.println(max);
	}
}
