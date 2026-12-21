package Stream_api;

import java.util.*;

public class CustomerOrder {
	String customer;
	Boolean isDelivered;
	List<String> foodItems;
	double billAMount;

	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	public Boolean getIsDelivered() {
		return isDelivered;
	}

	public void setIsDelivered(Boolean isDelivered) {
		this.isDelivered = isDelivered;
	}

	public List<String> getFoodItems() {
		return foodItems;
	}

	public void setFoodItems(List<String> foodItems) {
		this.foodItems = foodItems;
	}

	public double getBillAMount() {
		return billAMount;
	}

	public void setBillAMount(double billAMount) {
		this.billAMount = billAMount;
	}

	public CustomerOrder(String customer, Boolean isDelivered, List<String> foodItems, double billAMount) {
		this.customer = customer;
		this.isDelivered = isDelivered;
		this.foodItems = foodItems;
		this.billAMount = billAMount;
	}

	@Override
	public String toString() {
		return "CustomerOrder [customer=" + customer + ", isDelivered=" + isDelivered + ", foodItems=" + foodItems
				+ ", billAMount=" + billAMount + "]";
	}

	public static void main(String[] args) {

		List<CustomerOrder> orders = Arrays.asList(
				new CustomerOrder("Rahul", true, Arrays.asList("Pizza", "Burger"), 450),
				new CustomerOrder("Priya", false, Arrays.asList("Dosa", "Idli"), 180),
				new CustomerOrder("Asha", true, Arrays.asList("Biryani", "Chicken 65"), 550),
				new CustomerOrder("Kiran", true, Arrays.asList("Pizza", "Pasta"), 400),
				new CustomerOrder("Sneha", false, Arrays.asList("Burger", "Fries"), 250),
				new CustomerOrder("Arjun", true, Arrays.asList("Biryani", "Roti"), 350),
				new CustomerOrder("Divya", false, Arrays.asList("Dosa", "Vada"), 150),
				new CustomerOrder("Vikram", true, Arrays.asList("Pasta", "Pizza", "Coke"), 600),
				new CustomerOrder("Meera", true, Arrays.asList("Idli", "Dosa"), 200),
				new CustomerOrder("Rohit", false, Arrays.asList("Burger", "Pizza"), 500)
				);

		double sum = orders.stream().mapToDouble(m -> m.getBillAMount()).sum();
		System.out.println(sum);

		orders.stream().sorted(Comparator.comparingDouble(CustomerOrder::getBillAMount).reversed()).limit(2)
				.forEach(e -> System.out.println(e));
		

	}
}
