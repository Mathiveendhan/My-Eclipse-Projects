package Map;

import java.util.LinkedHashMap;
import java.util.Map;

public class Five_operations_Character {
	static int max;
	static char res;

	public static void main(String[] args) {
		char[] arr = { 'a', 'a', 'b', 'b', 'b', 'c' };
		Map<Character, Integer> m1 = new LinkedHashMap<Character, Integer>();
		for (char c : arr) {
			m1.put(c, m1.getOrDefault(c, 0) + 1);
		}
		m1.forEach((a, b) -> System.out.println(a + " " + b));
		m1.forEach((a, b) -> System.out.println(a + " " + b));
		System.out.println("//remove duplicate");
		m1.forEach((key, value) -> System.out.println(key));
		System.out.println("///print unique");
		m1.forEach((key, value) -> {
			if (value == 1)
				System.out.println(key);
		});
		System.out.println("//maximum");
		m1.forEach((key, value) -> {
			if (value > max) {
				max = value;
				res = key;
			}
		});
		System.out.println(res);
		System.out.println("//print duplicate");
		m1.forEach((key, value) -> {
			if (value > 1)
				System.out.println(key);

		});
	}

}
