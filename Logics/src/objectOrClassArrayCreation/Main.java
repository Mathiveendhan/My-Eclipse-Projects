package objectOrClassArrayCreation;

import java.util.Arrays;
import java.util.Comparator;

class Student {
	private String name;
	private int age;
	private char gender;
	private double marks;

	public Student(String name, int age, char gender, double marks) {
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

	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", gender=" + gender + ", marks=" + marks + "]";
	}
}

public class Main {
	public static void main(String[] args) {
//		Comparator<Student> com = new Comparator<Student>() {
//
//			public int compare(Student s1, Student s2) {
//				return (s1.getMarks() > s2.getMarks()) ? 1 : -1;
//			}
//		};

		Comparator<Student> com = (Student s1, Student s2) -> (s1.getMarks() > s2.getMarks()) ? 1 : -1;

		Student[] arr = { new Student("Arjun", 65, 'M', 78), new Student("Karna", 64, 'M', 75),
				new Student("Krishna", 66, 'M', 73), new Student("Bheema", 67, 'M', 85) };

//		for (int i = 0; i < arr.length; i++) {
//			for (int j = 0; j < arr.length - 1 - i; j++) {
		//// if (arr[j].getName().compareTo(arr[j + 1].getName()) > 0) {
//				if (arr[j].getMarks() > arr[j + 1].getMarks()) {
//					Student t = arr[j];
//					arr[j] = arr[j + 1];
//					arr[j + 1] = t;
//				}
//			}
//		}

		Arrays.sort(arr, com);
		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i].toString());
		}
	}
}
