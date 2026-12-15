package linkedHashMap;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public class Main {
	public static void main(String[] args) {
		Map<String, Integer> m = new LinkedHashMap();
		m.put("a", 1);
		m.put("b", 2);
		m.put("c", 3);
		m.put("d", 4);
		m.put("a", 5);
		// System.out.println(m.isEmpty());
		// m.clear();
//	System.out.println(m.get("a"));
//   System.out.println(m.containsKey("d"));
//	System.out.println(m.containsValue(5));
//
//   System.out.println(m.size());
//	System.out.println(m.values());
//	System.out.println(m.keySet());
//	System.out.println(m.entrySet());
//	System.out.println();

		for (Entry<String, Integer> x : m.entrySet()) {
			System.out.println(x.getKey() + " " + x.getValue());
		}
		System.out.println(m);

	}
}
