package ReverseString;

// Reverse only vowels
// Input: hello
// Output: holle

public class problem10 {
	static boolean isVowel(char ch) {
		return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u';
	}
	public static void main(String[] args) {
		String str = "hello";
		char[] ch = str.toCharArray();
		int l = 0, r = str.length() - 1;
		while (l < r) {
			if (isVowel(ch[l]) && isVowel(ch[r])) {
				char temp = ch[l];
				ch[l] = ch[r];
				ch[r] = temp;
				l++;
				r--;
			} else if (!isVowel(ch[l])) {
				l++;
			} else {
				r--;
			}
		}
		System.out.println(new String(ch));
	}
}
