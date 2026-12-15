package Stack;

import java.util.Stack;

public class Main1 {
	public static void main(String[] args) {
		Stack l1 = new Stack();                //push and add both do the samething
		l1.push(10);
		l1.push(10.5);
		l1.push("hello");
		l1.add('A');
		l1.add(true);
		System.out.println(l1);
		l1.add(3, "bye");
		System.out.println(l1);
		System.out.println("pop:");
		l1.pop();
		System.out.println(l1);
		l1.remove("hello");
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

		Stack l2 = new Stack();
		l2.add(10);
		l2.add(10.5);
		l2.add("hello");
		l2.add('A');
		l2.add(true);
		System.out.println(l1);
		l2.set(2, "byeee");
		System.out.println(l2);

		System.out.println("removeAll:");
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
