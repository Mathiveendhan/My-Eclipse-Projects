package Vector;

import java.util.Vector;
public class Parallelogram {
	static void area(Vector w,Vector h) {
		for(int i=0;i<w.size();i++) {
			int ww=(int) w.get(i);
			int hh=(int) h.get(i);
			int res=ww*hh;
			System.out.println(res);
		}
	}
	public static void main(String[] args) {
		Vector v1=new Vector(2);
		v1.add(3);
		v1.add(6);
		Vector v2=new Vector(2);
		v2.add(2);
		v2.add(8);
		area(v1,v2);
				
	}

}
