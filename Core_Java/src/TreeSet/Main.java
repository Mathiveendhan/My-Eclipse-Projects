package TreeSet;
import java.util.TreeSet;

public class Main {
	public static void main(String[] args) {

		TreeSet h1 = new TreeSet();

		h1.add(10);
		h1.add(20);
		h1.add(30);
		h1.add(40);

		System.out.println(h1);

		TreeSet h2 = new TreeSet();

		h2.add(30);
		h2.add(40);
		h2.add(50);
		h2.add(60);

		h1.addAll(h2);
		
		System.out.println(h1);
		
		h1.remove(10);
		System.out.println(h1.size());
		// h1.clear();
		System.out.println(h1);
		System.out.println(h1.isEmpty()); 
		h1.removeAll(h2); 
		System.out.println(h1);
//		h1.retainAll(h2); 
//		System.out.println(h1);
	}
}
