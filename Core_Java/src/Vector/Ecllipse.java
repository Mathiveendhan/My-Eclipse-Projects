package Vector;

import java.util.Vector;

public class Ecllipse {
	static void area(Vector a,Vector b) {
		for(int i=0;i<a.size();i++) {
			int aa=(int) a.get(i);
			int bb=(int) b.get(i);
			double pi=3.142;
			double res=pi*aa*bb;
			System.out.println(res);
		}
	}
	public static void main(String[] args) {
		Vector v1=new Vector(2);
		v1.add(3);
		v1.add(8);
		Vector v2=new Vector(2);
		v2.add(3);
		v2.add(4);
		area(v1,v2);
	}

}