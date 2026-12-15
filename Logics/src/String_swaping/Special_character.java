package String_swaping;

public class Special_character {
	public static void main(String[] args) {
		String str = "pr%og&r^a*mm#in@g";
		char[] ch = str.toCharArray();
		int i = 0, j = ch.length - 1;
		while (i < j) {
			while (i < j && (ch[i] >= 'A' && ch[i] <= 'Z') || (ch[i] >= 'a' && ch[i] <= 'z') || (ch[i] >= '0' && ch[i] <= '9')) {
				i++;
			}
			while (i < j && (ch[j] >= 'A' && ch[j] <= 'Z') || (ch[j] >= 'a' && ch[j] <= 'z') || (ch[j] >= '0' && ch[j] <= '9')) {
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
