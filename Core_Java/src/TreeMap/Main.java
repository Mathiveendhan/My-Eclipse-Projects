package TreeMap;

import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;

public class Main {
	public static void main(String[] args) {
		Map<Integer, Integer> m = new TreeMap();
		m.put(6778, 6776);
		m.put(4, 23);
		m.put(897, 1);
		m.put(334, 478);
		m.put(98, 523);
		// System.out.println(m.isEmpty());
		// m.clear();
		// System.out.println(m.get(4));
		// System.out.println(m.containsKey(98));
//	System.out.println(m.containsValue(1));
//
//   System.out.println(m.size());
//	System.out.println(m.values());
//	System.out.println(m.keySet());
//	System.out.println(m.entrySet());
//	System.out.println();

		for (Entry<Integer, Integer> x : m.entrySet()) {
			System.out.println(x.getKey() + " " + x.getValue());
		}
		System.out.println(m);

	}
}
