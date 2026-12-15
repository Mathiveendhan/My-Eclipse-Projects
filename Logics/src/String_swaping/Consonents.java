package String_swaping;

public class Consonents {
	static boolean isVowels(char c) {
		return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
	}

	public static void main(String[] args) {
		String str = "programming";
		char[] ch = str.toCharArray();
		int i = 0, j = ch.length - 1;
		while (i < j) {
			while (i < j && isVowels(ch[i])) {
				i++;
			}
			while (i < j && isVowels(ch[j])) {
				j--;
			}
			char t = ch[i];
			ch[i] = ch[j];
			ch[j] = t;
			i++;
			j--;
		}
		System.out.println(new String(ch));
	}
}
