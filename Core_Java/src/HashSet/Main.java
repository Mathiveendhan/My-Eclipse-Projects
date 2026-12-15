package HashSet;

import java.util.HashSet;

public class Main {
	public static void main(String[] args) {
		HashSet h1 = new HashSet();
		h1.add(10);
		h1.add(10.5);
		h1.add(true);
		h1.add("hello"); // 1
		System.out.println(h1);
		HashSet h2 = new HashSet();
		h2.add(32);
		h2.add(false);
		h2.add(4.3);
		h1.addAll(h2); // 2
		System.out.println(h1);
		h1.remove(10); // 3
		System.out.println(h1.size()); // 4
		h1.clear();// 5
		System.out.println(h1);
		System.out.println(h1.isEmpty()); // 6
		System.out.println(h1.contains(h2)); // 7
		h1.removeAll(h2); // 8
		h1.retainAll(h2); // 9

	}
}
