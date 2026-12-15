package ReverseString;

public class problem11 {

	static boolean isVowel(char ch) {
		return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u';
	}
	public static void main(String[] args) {
		String str = "programming";
		char[] ch = str.toCharArray();
		int l = 0, r = str.length() - 1;
		while (l < r) {
			if (isVowel(ch[l])) {
				l++;
			} else if (isVowel(ch[r])) {
				r--;
			} else {
				char temp = ch[l];
				ch[l] = ch[r];
				ch[r] = temp;

				l++;
				r--;
			}
		}

		System.out.println(new String(ch));
	}
}