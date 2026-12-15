package Wrapper_class_boxing_unboxing;

import java.util.ArrayList;

class TV {
	String Tname;
	int Tcost;
	String Tbrand;

	TV(String Tname, int Tcost, String Tbrand) {
		this.Tname = Tname;
		this.Tcost = Tcost;
		this.Tbrand = Tbrand;
	}

	public String toString() {
		return "TV ( Tname = " + Tname + ", Tcost = " + Tcost + ", Tbrand = " + Tbrand + " )";
	}

	public static void main(String[] args) {
		ArrayList<TV> t1 = new ArrayList<TV>();

		t1.add(new TV("LG", 20000, "Sung"));
		t1.add(new TV("LG", 200000, "Sun"));
		t1.add(new TV("LG", 2000000, "Sun"));

		for (int i = 0; i < t1.size(); i++) {
			Object o1 = t1.get(i);
			TV t = (TV) o1;
			System.out.println(t);
		}
	}
}
