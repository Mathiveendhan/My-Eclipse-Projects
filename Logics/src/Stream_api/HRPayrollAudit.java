package Stream_api;

import java.util.*;
import java.util.stream.*;

class Employee1 {
	String name;
	String department;
	double salary;
	int yearsOfExperience;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public int getYearsOfExperience() {
		return yearsOfExperience;
	}

	public void setYearsOfExperience(int yearsOfExperience) {
		this.yearsOfExperience = yearsOfExperience;
	}

	Employee1(String name, String department, double salary, int yearsOfExperience) {
		this.name = name;
		this.department = department;
		this.salary = salary;
		this.yearsOfExperience = yearsOfExperience;
	}

	@Override
	public String toString() {
		return "Employee1 [name=" + name + ", department=" + department + ", salary=" + salary + ", yearsOfExperience="
				+ yearsOfExperience + "]";
	}

}

public class HRPayrollAudit {
	public static void main(String[] args) {

		List<Employee1> l1 = Arrays.asList(new Employee1("John", "IT", 60000, 3), new Employee1("Alex", "HR", 45000, 4),
				new Employee1("Sam", "IT", 80000, 5), new Employee1("David", "HR", 50000, 1),
				new Employee1("Mike", "Finance", 70000, 6), new Employee1("Sara", "Finance", 90000, 3));

//		Map<String, Double> ans = l1.stream().filter(e -> e.getYearsOfExperience() > 2)
//				.collect(Collectors.groupingBy(e -> e.getDepartment()
//						,Collectors.averagingDouble(e -> e.getSalary())
//								));
//		ans.forEach((department, averageSalary) -> System.out.println(department + " : " + averageSalary));

		Map<String, List<Employee1>> ans = l1.stream().filter(e -> e.getYearsOfExperience() > 2)    
				.collect(Collectors.groupingBy(e -> e.getDepartment()));
 
		ans.forEach((department, Employee1) -> System.out.println(department + ":" + Employee1));
		

	}
}
