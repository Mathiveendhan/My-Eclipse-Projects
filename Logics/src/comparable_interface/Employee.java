package comparable_interface;

import java.util.Arrays;

public class Employee implements Comparable<Employee> {

	private String name;
	private int age;
	private char gender;
	private double marks;

	public Employee(String name, int age, char gender, double marks) {
		this.name = name;
		this.age = age;
		this.gender = gender;
		this.marks = marks;
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public char getGender() {
		return gender;
	}

	public double getMarks() {
		return marks;
	}

	public int compareTo(Employee emp) {
//		return this.name.compareTo(emp.name);
		return Integer.compare(this.age, emp.age);
	}

	@Override
	public String toString() {
		return "Employee [name=" + name + ", age=" + age + ", gender=" + gender + ", marks=" + marks + "]";
	}

	public static void main(String[] args) {
		Employee[] arr = { new Employee("Ram", 25, 'M', 98.0), new Employee("John", 23, 'M', 94.0),
				new Employee("Abdul", 27, 'M', 92.0) };
		
		
		// Functional interface returns collection objects, so Comparator is a functional interface.

		// Comparator interface is a functional interface, so we use a lambda expression. 
		//It handles only collection objects, so it is a functional interface.
		
		// Comparable interface is a normal interface, so we have to manually implement it into this class. 
		//It handles non-primitive data types.


		
		
		Arrays.sort(arr);

		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);

		}
	}

}
