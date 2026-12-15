package Vector;

import java.util.Vector;

public class Square {
	static void area(Vector a) {
		for(int i=0;i<a.size();i++) {
			int area=(int) a.get(i);
			int res=area*area;
			System.out.println(res);
		}
	}
public static void main(String[] args) {
	Vector v1=new Vector(2);
	v1.add(4);
	v1.add(6);
	area(v1);
}
}
