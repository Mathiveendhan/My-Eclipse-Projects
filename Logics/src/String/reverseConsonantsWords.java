package String;

public class reverseConsonantsWords {

	static void reverse(String s) {
		char[] str = s.toCharArray();
		int l = 0, r = str.length - 1;
		while (l < r) {
			char c = str[l];
			str[l] = str[r];
			str[r] = c;
			l++;
			r--;
		}
		System.out.print(new String(str) + " ");

	}

	public static void main(String[] args) {
		String s = "India is a sovereign secular democratic republic in south Asia";
		String s1 = s.replaceAll("[aieouAEIOU]", "");
		String[] str = s1.split(" ");
		for (String a : str) {
			reverse(a);
		}
	}

}
