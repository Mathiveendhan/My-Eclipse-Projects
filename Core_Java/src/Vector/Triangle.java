package Vector;

import java.util.Vector;

public class Triangle {
	static void area(Vector l,Vector b) {
		for(int i=0;i<l.size();i++) {
			int length=(int) l.get(i);
			int breadth=(int) b.get(i);
			double half=0.5;
			double res=half*breadth*length;
			System.out.println(res);
		}
	}
	public static void main(String[] args) {
		Vector v1=new Vector(2);
		v1.add(4);
		v1.add(6);
		System.out.println(v1);
		Vector v2=new Vector(2);
		v2.add(8);
		v2.add(2);
		System.out.println(v2);
		area(v1,v2);
	}

}
