package Stream_api;

import java.util.*;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Employees {

	private String ID;
	private String Name;
	private double Salary;
	private String Designation;
	private int Experience;
	private String Location;
	private String Gender;

	public Employees(String ID, String Name, double Salary, String Designation, int Experience, String Location,
			String Gender) {

		this.ID = ID;
		this.Name = Name;
		this.Salary = Salary;
		this.Designation = Designation;
		this.Experience = Experience;
		this.Location = Location;
		this.Gender = Gender;
	}

	public String getID() {
		return ID;
	}

	public String getName() {
		return Name;
	}

	public double getSalary() {
		return Salary;
	}

	public String getDesignation() {
		return Designation;
	}

	public int getExperience() {
		return Experience;
	}

	public String getLocation() {
		return Location;
	}

	public String getGender() {
		return Gender;
	}

	public static void display(Employees emp) {
		System.out.println("ID=" + emp.getID() + ", Name=" + emp.getName() + ", Salary=" + emp.getSalary()
				+ ", Designation=" + emp.getDesignation() + ", Experience=" + emp.getExperience() + ", Location="
				+ emp.getLocation() + ", Gender=" + emp.getGender());
	}
}

public class Main2 {

	static List<Employees> l1 = new ArrayList<>();

	public static void GreaterThan90k() {

		List<Employees> ans = l1.stream().filter(emp -> emp.getSalary() > 90000).collect(Collectors.toList());

		ans.forEach(Employees::display);
	}

	public static void femaleMaxExperience() {

		Employees max = l1.stream().filter(e -> e.getGender().equals("F"))
				.max(Comparator.comparingInt(emp -> emp.getExperience())).get();

		Employees.display(max);
	}

	public static void maleMaxExperience() {

		Employees max = l1.stream().filter(e -> e.getGender().equals("M"))
				.max(Comparator.comparingInt(Employees::getExperience)).get();

		Employees.display(max);
	}

	public static void hydrabedLocation() {
		List<Employees> ans = l1.stream().filter(e -> e.getLocation().equalsIgnoreCase("Hyderabad"))
				.collect(Collectors.toList());
		ans.forEach(e -> Employees.display(e));
	}

	public static void countFemale() {
		long count = (int) l1.stream().filter(e -> e.getGender().equals("F")).count();
		System.out.println(count);

	}

	public static void betweenSalary() {
		long count = l1.stream().filter(e -> e.getSalary() > 70000 && e.getSalary() < 120000).count();
		System.out.println(count);
	}

	public static void startWithA() {
		l1.stream().filter(e -> e.getName().startsWith("A")).forEach(Employees::display);
	}

	public static void endsWithA() {
		l1.stream().filter(e -> e.getName().endsWith("a")).forEach(Employees::display);
	}

	public static void top3HighestPaidEmployees() {
		List<Employees> e1 = l1.stream().sorted(Comparator.comparingDouble(e -> ((Employees) e).getSalary()).reversed()).limit(3)
				.collect(Collectors.toList());
//		l1.stream().sorted(Comparator.comparingDouble(Employees::getSalary).reversed()).limit(3).forEach(Employees::display);
		e1.forEach(Employees::display);
	}

	public static void skipFirstThreeEmployees() {
		List<Employees> ans = l1.stream().skip(3).collect(Collectors.toList());
		ans.forEach(Employees::display);
	}

	public static void secondHighestSalary() {
//		Employees sec = l1.stream().sorted(Comparator.comparingDouble(e -> e.getSalary())).skip(1).findFirst().get();
//		Employees.display(sec);
		l1.stream().sorted(Comparator.comparingDouble(e -> ((Employees) e).getSalary()).reversed()).skip(1).findFirst()
				.ifPresent(e -> System.out.println(e));
		;
	}

	public static void uniqueLocationOnly() {
		List<String> ans = l1.stream().map(e -> e.getLocation()).distinct().collect(Collectors.toList());
		ans.forEach(System.out::println);
//		ans.forEach(s->System.out.println(s));
	}

	public static void sortByExperience() {
		List<Employees> ans = l1.stream().sorted(Comparator.comparingInt(e -> e.getExperience()))
				.collect(Collectors.toList());
		ans.forEach(Employees::display);
	}

	public static void first3Femaleemployees() {
		l1.stream().filter(e -> e.getGender().equals("F")).limit(3).forEach(Employees::display);
	}

	public static void sortBySalarySkipFirst5() {
		List<Employees> ans = l1.stream().sorted(Comparator.comparingDouble(e -> e.getSalary())).skip(5)
				.collect(Collectors.toList());
		ans.forEach(Employees::display);
	}

	public static void convertNameToLowerCase() {
//		l1.stream().map(e->e.getName().toLowerCase()).forEach(System.out::println);
		l1.stream().map(e -> e.getName().toLowerCase()).forEach(e -> System.out.println(e));
	}

	public static void findEmployeeHaveACharacter() {
//		l1.stream().filter(e->e.getName().toLowerCase().contains("a")).forEach(e->Employees.display(e));
//		l1.stream().filter(e->e.getName().toLowerCase().contains("a")).forEach(e->e.display(e));      //in java,you can access a static method using an object reference, but it is not recommended.
		l1.stream().filter(e -> e.getName().toLowerCase().contains("a")).forEach(Employees::display);

	}

	public static void sortByLocationThenBySalaryDesc() {
		l1.stream().sorted(Comparator.comparing(Employees::getLocation))
				.sorted(Comparator.comparingDouble(e -> ((Employees) e).getSalary()).reversed())
				.forEach(Employees::display);
	}

	public static void locHydDesignationJavaFullStack() {
		List<Employees> ans = l1.stream().filter(e -> e.getLocation().equalsIgnoreCase("hyderabad")
				&& e.getDesignation().equalsIgnoreCase("Java full stack")).collect(Collectors.toList());
		// ans.forEach(Employees::display);
		ans.forEach(System.out::println);
	}

	public static void countJavaFullSTackDev() {
		int total = (int) l1.stream().filter(e -> e.getDesignation().equalsIgnoreCase("java full stack")).count();
		System.out.println(total);
	}

	public static void top2MostExperiencedFemale() {
		l1.stream().filter(e -> e.getGender().equals("F")).sorted(Comparator.comparingDouble(e -> e.getExperience()))
				.limit(2).forEach(Employees::display);
	}

	public static void thirdHighestPaid() {
//		l1.stream().sorted(Comparator.comparingDouble(e->((Employees) e).getSalary()).reversed()).skip(2).limit(1).forEach(e->Employees.display(e));

//		Employees e1=l1.stream().sorted(Comparator.comparingDouble(e->((Employees) e).getSalary()).reversed()).skip(2).limit(1).findFirst().get();
//		Employees.display(e1);

		Employees.display(
				l1.stream().sorted(Comparator.comparingDouble(e -> e.getSalary())).skip(2).limit(1).findFirst().get()); //findFirst() is used to store the first value in an Optional, while get() is used to retrieve the value from the Optional.
	}

	public static void employeeswhoseExperienceIsBetween3And6YearsAndSortBySalary() {
		List<Employees> ans = l1.stream().filter(e -> e.getExperience() > 3 && e.getExperience() < 6)
				.sorted(Comparator.comparingDouble(e -> e.getSalary())).collect(Collectors.toList());
		ans.forEach(e -> Employees.display(e));
	}

	public static void salaryGreaterThanAverageSalary() {
		double avg = l1.stream().mapToDouble(e -> e.getSalary()).average().orElse(0);
		System.out.println("Average salary:" + avg);
		l1.stream().filter(e -> e.getSalary() > avg).forEach(e -> Employees.display(e));
	}

	public static void peekToDisplayEmployeeNames() {
		l1.stream().peek(e -> Employees.display(e)).map(e -> e.getName()).peek(e -> System.out.println(e))
				.forEach(System.out::println); // All three operations (peek, peek, and forEach) are executed,forEach,employee object in the Employees list.
	}

	public static void top3HighestPaidFemaleEmployees() {
//		l1.stream().filter(e->e.getGender().equalsIgnoreCase("F")).sorted(Comparator.comparingDouble(Employees::getSalary)).limit(3).forEach(e->Employees.display(e));
		l1.stream().filter(e -> e.getGender().equalsIgnoreCase("F"))
				.sorted(Comparator.comparingDouble(Employees::getSalary)).limit(3).forEach(Employees::display);
	}

	public static void SalaryDescendingOrderdisplayNames() {
		List<Employees> ans=l1.stream().sorted(Comparator.comparingDouble(e->((Employees) e).getSalary()).reversed()).limit(3).collect(Collectors.toList());
		ans.forEach(Employees::display);
	}
	
	public static void employeeswhoseLocationBengaluruOrHyderabad() {
		l1.stream().filter(e->e.getLocation().equalsIgnoreCase("Bengaluru") || e.getLocation().equalsIgnoreCase("Hyderabad")).forEach(e->Employees.display(e));
		}
	
	public static void designationEndsWithDeveloper() {
		l1.stream().filter(e->e.getDesignation().endsWith("Developer")).forEach(Employees::display);
	}
	
	public static void groupByLocation() {
		Map<String, List<Employees>> ans=l1.stream().collect(Collectors.groupingBy(e->e.getLocation()));
//		ans.forEach((loc,emp)->System.out.println(loc+" "+Employees.display(emp)));                          //in one location,can have many employee details,so you cant use forEach like normal
		ans.forEach((loc,emp)->{
			System.out.println(loc+":");
			emp.forEach(Employees::display);
		});
	}

	public static void highestPaidEmployeeEachLocation() {
		
	}
	public static void main(String[] args) {

		l1.add(new Employees("101", "Asha", 85000, "Java Full Stack", 5, "Bengaluru", "F"));
		l1.add(new Employees("102", "Rahul", 75000, "Python Developer", 3, "Hyderabad", "M"));
		l1.add(new Employees("103", "Priya", 95000, "Software Tester", 6, "Chennai", "F"));
		l1.add(new Employees("104", "Arjun", 65000, "Frontend Developer", 2, "Pune", "M"));
		l1.add(new Employees("105", "Sneha", 110000, "Java Developer", 7, "Bengaluru", "F"));
		l1.add(new Employees("106", "Vikram", 80000, "Backend Developer", 4, "Mumbai", "M"));
		l1.add(new Employees("107", "Kavya", 90000, "Data Analyst", 5, "Hyderabad", "F"));
		l1.add(new Employees("108", "Rohit", 120000, "Full Stack Developer", 8, "Delhi", "M"));
		l1.add(new Employees("109", "Meera", 70000, "UI/UX Designer", 3, "Chennai", "F"));
		l1.add(new Employees("110", "Kiran", 100000, "DevOps Engineer", 6, "Pune", "M"));
		l1.add(new Employees("111", "Ananya", 88000, "Java Full Stack", 4, "Hyderabad", "F"));
		l1.add(new Employees("112", "Suresh", 72000, "Python Developer", 3, "Bengaluru", "M"));
		l1.add(new Employees("113", "Divya", 105000, "Java Full Stack", 7, "Chennai", "F"));
		l1.add(new Employees("114", "Karthik", 68000, "Frontend Developer", 2, "Hyderabad", "M"));
		l1.add(new Employees("115", "Pooja", 115000, "Java Developer", 8, "Hyderabad", "F"));
		l1.add(new Employees("116", "Manoj", 82000, "Backend Developer", 5, "Mumbai", "M"));
		l1.add(new Employees("117", "Ishita", 92000, "Java Full Stack", 6, "Hyderabad", "F"));
		l1.add(new Employees("118", "Aditya", 125000, "Full Stack Developer", 9, "Delhi", "M"));
		l1.add(new Employees("119", "Neha", 76000, "UI/UX Designer", 3, "Chennai", "F"));
		l1.add(new Employees("120", "Varun", 108000, "DevOps Engineer", 6, "Pune", "M"));

		// hydrabedLocation();
		// GreaterThan90k();
		// femaleMaxExperience();
		// maleMaxExperience();
		// betweenSalary();
		// countFemale();
		// startWithA();
		// endsWithA();
		// top3HighestPaidEmployees();
		// skipFirstThreeEmployees();
		// secondHighestSalary();
		// uniqueLocationOnly();
		// sortByExperience();
		// first3Femaleemployees();
		// sortBySalarySkipFirst5();
		// convertNameToLowerCase();
		// findEmployeeHaveACharacter();
		// sortByLocationThenBySalaryDesc();
		// locHydDesignationJavaFullStack();
		// countJavaFullSTackDev();
		// top2MostExperiencedFemale();
		// thirdHighestPaid();
		// salaryGreaterThanAverageSalary();
		// peekToDisplayEmployeeNames();
		// employeeswhoseExperienceIsBetween3And6YearsAndSortBySalary();
		// top3HighestPaidFemaleEmployees();
		//SalaryDescendingOrderdisplayNames();
		//employeeswhoseLocationBengaluruOrHyderabad();
		//designationEndsWithDeveloper();
		//groupByLocation();
	}




}
