package String_swaping;


public class space {
	public static void main(String[] args) {
		String str = "i love india";
		char[] ch = str.toCharArray();
		int i = 0, j = ch.length - 1;
		while (i < j) {
			while (i < j && ch[i]==' ') {
				i++;
			}
			while (i < j && ch[i]==' ') {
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

