
package Vector;

import java.util.Vector;

class Main1 {
    public static void main(String[] args) {

        Vector v1 = new Vector();

        v1.add(10);
        v1.add(20.5);
        v1.add('A');
        v1.add(false);
        v1.add("hello");
        v1.add(10);
        
        System.out.println(v1);

        v1.add(2, 30.5);
        
      System.out.println(v1);
        
        v1.remove(30.5); 
        v1.remove(2);

        System.out.println(v1);

        //v1.clear();

        //System.out.println(v1.isEmpty());



//        v1.set(4, "hi");
//
//        System.out.println(v1.get(5));
//        
//        System.out.println(v1.contains("hello"));

        Vector v2 = new Vector();

        v2.add(10);
        v2.add(true);
        v2.add('B');
        v2.add("hi");
        v2.add("hello");
        
        System.out.println(v2);

//        v1.addAll(v2);
//        
//        System.out.println(v1);
        
        v1.addAll(4, v2);
        
        System.out.println(v1);

        v1.removeAll(v2);    // it removes the common elements that are present in both vector
        System.out.println(v1);
        
//        v1.retainAll(v2);  // it removes the not common elements that are present in both vector
//        System.out.println(v1);

       // System.out.println(v1);
    }
}
