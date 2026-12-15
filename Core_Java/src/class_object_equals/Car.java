package class_object_equals;

public class Car {
	String model;
	String type;
	int cost;
	Car(String model,String type,int cost){
		this.model=model;
		this.type=type;
		this.cost=cost;
	}
	public boolean equals(Object obj) {
		Car c2=(Car)obj;
		return this.model==c2.model;
	}
	public static void main(String[] args) {
		Car c1=new Car("Thar","Petrol",2000000);
		Car c2=new Car("BMW","disel",789900);
		if(c1.equals(c2)) {
			System.out.println("same");
			
		}
		else {
			System.out.println("different");
		}
	}

}