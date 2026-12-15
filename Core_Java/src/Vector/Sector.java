package Vector;

import java.util.Vector;
public class Sector {
	static void area(Vector r,Vector thetha) {
		for(int i=0;i<r.size();i++) {
			int rr=(int) r.get(i);
			int t=(int) thetha.get(i);
			double res=0.5*rr*rr*t;
			System.out.println(res);
		}
	}
	public static void main(String[] args) {
		Vector v1=new Vector(2);
		v1.add(2);
		v1.add(4);
		Vector v2=new Vector(2);
		v2.add(60);
		v2.add(50);
		area(v1,v2);
	}

}