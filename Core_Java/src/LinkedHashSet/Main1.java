package LinkedHashSet;

import java.util.LinkedHashSet;

public class Main1 {
	public static void main(String[] args) {
		LinkedHashSet l1=new LinkedHashSet();
		l1.add(10);
		l1.add(10.5);
		l1.add("hello");
		l1.add('A');
		l1.add(true);
		System.out.println(l1);
		System.out.println(l1.size());
		System.out.println(l1.contains(true));
		l1.clear();
		
		l1.add(10);
		l1.add(10.5);
		l1.add("hello");
		l1.add('A');
		l1.add(true);
		
		LinkedHashSet l2=new LinkedHashSet();
		l2.add(10);
		l2.add(11.5);
		l2.add("byee");
		l2.add('A');
		l2.add(true);
		
		l1.addAll(l2);
		System.out.println(l1);
			
//		l1.retainAll(l2);
//		System.out.println(l1);
		
		l1.removeAll(l2);
		System.out.println(l1);

		
	}
}
