package class_object_equals;

public class Mobile {
	int cost;
	String name;
	String color;
	Mobile(int cost,String name,String color){
		this.cost=cost;
		this.name=name;
		this.color=color;
	}
	public boolean equals(Object obj) {
		
		Mobile m2=(Mobile)obj;
		return this.cost==m2.cost ;
		
	}
	public static void main(String[] args) {
		Mobile m1=new Mobile(25000,"realme","pink");
		Mobile m2=new Mobile(30000,"realme","blue");
		System.out.println(m1.equals(m2));
	}

}
