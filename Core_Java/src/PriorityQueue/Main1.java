package PriorityQueue;


import java.util.PriorityQueue;

public class Main1 {
	public static void main(String[] args) {
		PriorityQueue p1 = new PriorityQueue(); 
		p1.add(20);
		p1.add(10);
		p1.add(40);
		p1.add(30);
		p1.add(60);
		p1.add(50);
		System.out.println(p1);
		p1.remove(20);
		System.out.println(p1);
		System.out.println(p1.size());
		p1.clear();
		System.out.println(p1);
		System.out.println(p1.isEmpty());
		p1.add(20);
		p1.add(10);
		p1.add(40);
		p1.add(30);
		p1.add(60);
		p1.add(50);
		System.out.println(p1);
		System.out.println("contains 30 :"+p1.contains(30));
		
		PriorityQueue p2 = new PriorityQueue(); 
		p2.add(20);
		p2.add(15);
		p2.add(40);
		p2.add(35);
		p2.add(60);
		p2.add(55);
		System.out.println();
		System.out.println("removeAll :");
		System.out.println(p1);
		p1.removeAll(p2);
		System.out.println(p1);
		
		p1.add(20);
		p1.add(40);
		p1.add(60);
		
		System.out.println();
		System.out.println("retainAll :");
		System.out.println(p1);
		p1.retainAll(p2);
		System.out.println(p1);
		
		
		
		
		
		
		
	}
}

