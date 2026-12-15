package interface_program;

interface Nike{
	void Shoes();
}
interface Puma extends Nike{
	void bags();
}
class Rajoutlet implements Puma{
	public void Shoes(){
		System.out.println("Nike Shoes");
	}

	public void bags() {
		System.out.println("Puma Bags");
	}
}
public class Mainclass3 {
	public static void main(String[] args) {
		Rajoutlet r1=new Rajoutlet();
		r1.bags();
		r1.Shoes();
	}
}
