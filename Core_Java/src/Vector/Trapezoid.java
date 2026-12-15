package Vector;

import java.util.Vector;

public class Trapezoid {
	static void area(Vector a, Vector b,Vector h) {
		for(int i=0;i<a.size();i++) {
			int aa=(int) a.get(i);
			int bb=(int) b.get(i);
			int hh=(int) h.get(i);
			double half=0.5;
			double res=(aa+bb)*hh/2;
			System.out.println(res);
		}
	}
	public static void main(String[] args) {
		Vector v1=new Vector(2);
		v1.add(2);
		v1.add(4);
		Vector v2=new Vector(2);
		v2.add(3);
		v2.add(4);
		Vector v3=new Vector(2);
		v3.add(6);
		v3.add(7);
		area(v1,v2,v3);
	}

}
