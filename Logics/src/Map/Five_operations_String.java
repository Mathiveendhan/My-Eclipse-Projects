package Map;

import java.util.LinkedHashMap;
import java.util.Map;

public class Five_operations_String {
	static int max;
	static String res;

	public static void main(String[] args) {
		String[] arr = { "java", "is", "easy", "is", "program" };
		Map<String, Integer> m1 = new LinkedHashMap<String, Integer>();
		for (String c : arr) {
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
