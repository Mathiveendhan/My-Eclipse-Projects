package pass_By_reference;


class swathiHotel{
	void food() {
		System.out.println("Dosa");
	}
}
class zomato{
	static void delivery(swathiHotel s2) {
		s2.food();
	}
}
public class Customer {
 public static void main(String[] args) {
	swathiHotel s1=new swathiHotel();
	zomato.delivery(s1);
}
}
