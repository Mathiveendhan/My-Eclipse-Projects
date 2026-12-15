package class_object_equals;

public class Bike {
	int cost;
	Bike(int cost){
		this.cost=cost;
	}
	public boolean equals(Object obj) {
		Bike b2=(Bike)obj;
		return this.cost==b2.cost;
	}
	public static void main(String[] args) {
		Bike b1=new Bike(2800000);
		Bike b2=new Bike(28099000);	
		if(b1.equals(b2)) {
			System.out.println("same");
		}
		else {
			System.out.println("different");
		}
	}

}