package class_object_toString;

public class Car {
	int cost;
	String model;
	String type;
	Car(int cost,String model,String type){
		this.cost=cost;
		this.model=model;
		this.type=type;
	}
	public String toString() {
		return this.cost+" "+this.model+" "+this.type;
	}
	public static void main(String[] args) {
		Car c1=new Car(20000,"Thar","pertrol");
		System.out.println(c1);
	}
	
	

}