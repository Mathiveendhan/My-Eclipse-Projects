package class_object_toString;

public class Laptop {
	String name;
	int cost;
	String brand;
	Laptop(String name,int cost,String brand){
		this.name=name;
		this.cost=cost;
		this.brand=brand;
	}
	public String toString() {
		return this.name+" "+this.cost+" "+this.brand;
	}
	public static void main(String[] args) {
		Laptop l1=new Laptop("laptop",25000,"Dell");
		System.out.println(l1);
	}

}