package class_object_toString;

public class Home {
	String name;
	String color;
	int cost;
	Home(String name,String color,int cost){
		this.name=name;
		this.color=color;
		this.cost=cost;
	}
	public String toString() {
		return this.name+" "+this.color+" "+this.cost;
	}
	public static void main(String[] args) {
		Home h1=new Home("Samudi illam","yellow",5000000);
		System.out.println(h1);
	}

}
