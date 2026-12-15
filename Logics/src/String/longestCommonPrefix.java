package String;

public class longestCommonPrefix {
	public static String longestCommonPrefix(String[] str) {
		String compare = str[0];
		for (int i = 1; i < str.length; i++) {
			while (str[i].indexOf(compare) != 0) {
				compare = compare.substring(0, compare.length() - 1);
			}
		}
		return compare;
	}

	public static void main(String[] args) {
		String[] str = { "flower", "flow", "flight" };
		System.out.println(longestCommonPrefix(str));
	}
}
