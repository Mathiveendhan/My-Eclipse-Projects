package String_swaping;

public class UpperCase {
	public static void main(String[] args) {
		String str = "ExpecTioNHandLINg";
		char[] ch = str.toCharArray();
		int i = 0, j = ch.length - 1;
		while (i < j) {
			while (i < j && (ch[i] >= 'a' && ch[i] <= 'z')) {
				i++;
			}
			while (i < j && (ch[j] >= 'a' && ch[j] <= 'z')) {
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
