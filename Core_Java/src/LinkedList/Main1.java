package LinkedList;

import java.util.LinkedList;

public class Main1 {
	public static void main(String[] args) {
		LinkedList l1 = new LinkedList();
		l1.add(10);
		l1.add(10.5);
		l1.add("hello");
		l1.add('A');
		l1.add(true);
		System.out.println(l1);
		l1.add(3, "bye");
		System.out.println(l1);
		l1.remove("hello");
		l1.remove(1);
		System.out.println(l1);
		l1.add(1, 10.5);
		l1.add(2, "hello");
		System.out.println(l1);

		System.out.println(l1.size());
		l1.clear();
		System.out.println(l1);

		l1.add(10);
		l1.add(10.5);
		l1.add("hello");
		l1.add('A');
		l1.add(true);
		System.out.println(l1);
		System.out.println(l1.isEmpty());

		System.out.println(l1.get(0));
		l1.set(1, 11.5);
		System.out.println(l1);

		System.out.println(l1.contains(10.5));

		LinkedList l2 = new LinkedList();
		l2.add(10);
		l2.add(10.5);
		l2.add("hello");
		l2.add('A');
		l2.add(true);
		System.out.println(l1);
		l2.set(2, "byeee");
		System.out.println(l2);

		System.out.println("removeALL:");
		l1.removeAll(l2);
		System.out.println(l1);
		l1.clear();
		l2.add(10);
		l2.add(10.5);
		l2.add("hello");
		l2.add('A');
		l2.add(true);
		System.out.println("retainAll:");
		l1.retainAll(l2);
		System.out.println(l1);

	}
}
