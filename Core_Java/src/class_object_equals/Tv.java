package class_object_equals;

public class Tv {
	String name;
	Tv(String name){
		this.name=name;
	}
	public boolean equals(Object obj) {
		Tv t2=(Tv)obj;
		return this.name==t2.name;
	}
	public static void main(String[] args) {
		Tv t1=new Tv("Samsung");
		Tv t2=new Tv("SAMUSUNG");
		if(t1.equals(t2)) {
			System.out.println("same");
		}
		else{
			System.out.println("different");
		}
	}

}
