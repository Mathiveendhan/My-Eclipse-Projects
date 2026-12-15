package ArrayList;

import java.util.ArrayList;

class Main1 {
    public static void main(String[] args) {

        ArrayList a1 = new ArrayList();

        a1.add(10);
        a1.add(20.5);
        a1.add('A');
        a1.add(false);
        a1.add("hello");
        a1.add(10);

        System.out.println(a1);

        a1.add(2, 30.5);

        System.out.println(a1);

        a1.remove(30.5);
        a1.remove(2);

        System.out.println(a1);

        // a1.clear();

        // System.out.println(a1.isEmpty());

        // a1.set(4, "hi");

        // System.out.println(a1.get(5));

        // System.out.println(a1.contains("hello"));

        ArrayList a2 = new ArrayList();

        a2.add(10);
        a2.add(true);
        a2.add('B');
        a2.add("hi");
        a2.add("hello");

        System.out.println(a2);

        // a1.addAll(a2);

        // System.out.println(a1);

        a1.addAll(4, a2);

        System.out.println(a1);

        a1.removeAll(a2);

        System.out.println(a1);

        // a1.retainAll(a2);

        // System.out.println(a1);
    }
}