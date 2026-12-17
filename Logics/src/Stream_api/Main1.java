package Stream_api;

import java.util.*;

class Employee {
	private String ID;
	private String Name;
	private String Salary;
	private String Designation;
	private String Experience;
	private String Location;
	private String Gender;

	public String getID() {
		return ID;
	}

	public void setID(String iD) {
		ID = iD;
	}

	public String getName() {
		return Name;
	}

	public void setName(String name) {
		Name = name;
	}

	public String getSalary() {
		return Salary;
	}

	public void setSalary(String salary) {
		Salary = salary;
	}

	public String getDesignation() {
		return Designation;
	}

	public void setDesignation(String designation) {
		Designation = designation;
	}

	public String getExperience() {
		return Experience;
	}

	public void setExperience(String experience) {
		Experience = experience;
	}

	public String getLocation() {
		return Location;
	}

	public void setLocation(String location) {
		Location = location;
	}

	public String getGender() {
		return Gender;
	}

	public void setGender(String gender) {
		Gender = gender;
	}

	public Employee(String iD, String name, String salary, String designation, String experience, String location,
			String gender) {
		ID = iD;
		Name = name;
		Salary = salary;
		Designation = designation;
		Experience = experience;
		Location = location;
		Gender = gender;
	}

	@Override
	public String toString() {
		return "Employee [ID=" + ID + ", Name=" + Name + ", Salary=" + Salary + ", Designation=" + Designation
				+ ", Experience=" + Experience + ", Location=" + Location + ", Gender=" + Gender + "]";
	}

}

public class Main1 {
	public static void main(String[] args) {
		List<Employee> l1 = new ArrayList<>();

		l1.add(new Employee("101", "Asha", "85000", "Java Full Stack", "5", "Bengaluru", "F"));
		l1.add(new Employee("102", "Rahul", "75000", "Python Developer", "3", "Hyderabad", "M"));
		l1.add(new Employee("103", "Priya", "95000", "Software Tester", "6", "Chennai", "F"));
		l1.add(new Employee("104", "Arjun", "65000", "Frontend Developer", "2", "Pune", "M"));
		l1.add(new Employee("105", "Sneha", "110000", "Java Developer", "7", "Bengaluru", "F"));
		l1.add(new Employee("106", "Vikram", "80000", "Backend Developer", "4", "Mumbai", "M"));
		l1.add(new Employee("107", "Kavya", "90000", "Data Analyst", "5", "Hyderabad", "F"));
		l1.add(new Employee("108", "Rohit", "120000", "Full Stack Developer", "8", "Delhi", "M"));
		l1.add(new Employee("109", "Meera", "70000", "UI/UX Designer", "3", "Chennai", "F"));
		l1.add(new Employee("110", "Kiran", "100000", "DevOps Engineer", "6", "Pune", "M"));

//		for (Employee e : l1) {
//			System.out.println(e);
//		}

//		l1.stream().filter(e1->e1.getLocation().equals("Hyderabad"))
		////		.forEach(e1->System.out.println(e1));
//		.forEach(System.out::println);

//		l1.stream().filter(e1->Integer.parseInt(e1.getSalary())>80000).forEach(System.out::println);

//		l1.stream().filter(e1->Integer.parseInt(e1.getExperience())>5).forEACach(System.out::println);

//		l1.stream().map(e1->e1.getName().toUpperCase()).forEach(System.out::println);

//		l1.stream().map(e->e.getName()+" "+e.getDesignation()).forEach(System.out::println);

//		l1.stream().filter(e->Integer.parseInt(e.getSalary())>80000).forEach(System.out::println);
		
		

		//////////// Sorting(Ascending) ////////////////////

//		l1.stream().sorted(Comparator.comparingInt(e->Integer.parseInt(e.getSalary()))).forEach(System.out::println);

//		l1.stream().map(e->Integer.parseInt(e.getSalary())).sorted().forEach(System.out::println);

		
		//////////// Sorting(Descending) //////////////////// 

//		l1.stream()
//		        .sorted(Comparator.comparingInt((Employee e) -> Integer.parseInt(e.getSalary()))
//				.reversed())
//				.forEach(System.out::println);
		
//		l1.stream()
//        .sorted(Comparator.comparingInt((Employee e) -> Integer.parseInt(e.getSalary()))
//		.reversed())
//		.forEach(System.out::println);

//		l1.stream().map(e->Integer.parseInt(e.getSalary())).sorted(Comparator.reverseOrder()).forEach(e->System.out.println(e));

		//////// max ////////
//		l1.stream().max(Comparator.comparingInt(e->Integer.parseInt(e.getSalary()))).ifPresent(System.out::println);
		
		
		/////////// min //////////
//		l1.stream().min(Comparator.comparingInt(e->Integer.parseInt(e.getSalary()))).ifPresent(System.out::println);
		
		l1.stream().filter(e->Integer.parseInt(e.getSalary())<90000).forEach(System.out::println); 
		

	}
}
