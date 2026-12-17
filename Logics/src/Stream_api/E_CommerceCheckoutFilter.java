package Stream_api;

import java.util.*;

class Order {
	private String status;
	private double amount;
	private String customerEmail;
	

	public String getStatus() {
		return status;
	}


	public void setStatus(String status) {
		this.status = status;
	}


	public double getAmount() {
		return amount;
	}


	public void setAmount(double amount) {
		this.amount = amount;
	}


	public String getCustomerEmail() {
		return customerEmail;
	}


	public void setCustomerEmail(String customerEmail) {
		this.customerEmail = customerEmail;
	}


	public Order(String status, double amount, String customerEmail) {
		this.status = status;
		this.amount = amount;
		this.customerEmail = customerEmail;
	}


	
	
}

public class E_CommerceCheckoutFilter {
	public static void main(String[] args) {

		List<Order> l1 = Arrays.asList(new Order("DELIVERED", 6000, "John@gmail.com"),
				new Order("CANCELLED", 7000, "Alex@gmail.com"), new Order("DELIVERED", 8000, "JOHN@gmail.com"),
				new Order("DELIVERED", 4000, "Sam@gmail.com"), new Order("DELIVERED", 9000, "Alice@gmail.com"));

//		l1.stream().filter(e->e.getStatus().equalsIgnoreCase("delivered") && e.getAmount()>5000).map(e->e.getCustomerEmail().toLowerCase()).distinct().sorted().forEach(s->System.out.println(s));    //it returns string only
		l1.stream().filter(e->e.getStatus().equalsIgnoreCase("delivered") && e.getAmount()>5000).map(e->e.getCustomerEmail().toLowerCase())
		.distinct().sorted()
		.forEach(System.out::println);    //it returns string only

	}
}
