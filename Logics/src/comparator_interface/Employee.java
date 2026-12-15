package comparator_interface;

import java.util.Arrays;
import java.util.Comparator;

public class Employee {
	private String name;
	private int age;
	private String ID;
	private double salary;
	private String location;

	public Employee(String name, int age, String i, double salary, String location) {
		this.name = name;
		this.age = age;
		this.ID = i;
		this.salary = salary;
		this.location = location;
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public String getID() {
		return ID;
	}

	public double getSalary() {
		return salary;
	}

	public String getLocation() {
		return location;
	}

	@Override
	public String toString() {
		return "Employee [name=" + name + ", age=" + age + ", ID=" + ID + ", salary=" + salary + ", location="
				+ location + "]";
	}

	public static void main(String[] args) {

//		Comparator<Employee> com=new Comparator<Employee>() {
//			public int compare(Employee e1,Employee e2) {
//				return (e1.getName().compareTo(e2.getName())>0)?1:-1;
//			} 
//		};

		// employee name
//		Comparator<Employee> com = (Employee e1, Employee e2) -> e1.getName().compareTo(e2.getName()) > 0 ? 1 : -1;
		// employee age
//		Comparator<Employee> com = (Employee e1, Employee e2) -> e1.getAge() > e2.getAge() ? 1 : -1;
		// employee ID
//		Comparator<Employee> com = (Employee e1, Employee e2) -> e1.getID().compareTo(e2.getID())>0 ? 1 : -1;
		// employee location
//		Comparator<Employee> com = (Employee e1, Employee e2) -> e1.getLocation().compareTo(e2.getLocation())>0 ? 1 : -1;
		// employee salary
		Comparator<Employee> com = (Employee e1, Employee e2) -> e1.getSalary() > e2.getSalary() ? 1 : -1;

		Employee[] arr = { new Employee("Ram", 25, "A1", 500000, "Bengaluru"),
				new Employee("John", 27, "A3", 400000, "Chennai"), new Employee("abdul", 29, "A2", 800000, "Hydrabad"),
				new Employee("Krishna", 24, "A4", 700000, "Bengaluru") };

		// Functional interface returns collection objects, so Comparator is a
		// functional interface.

		// Comparator interface is a functional interface, so we use a lambda expression.
		// It handles only collection objects, so it is a functional interface.

		// Comparable interface is a normal interface, so we have to manually implement it into this class.
		// It handles non-primitive data types.

		Arrays.sort(arr, com);

		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}

	}

}
