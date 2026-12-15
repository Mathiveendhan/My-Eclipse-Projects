package class_object_equals;

public class Employee {
    int Emp_id;
    double Emp_sal;
    char Emp_grade;

    Employee(int Emp_id, double Emp_sal, char Emp_grade) {
        this.Emp_id = Emp_id;
        this.Emp_sal = Emp_sal;
        this.Emp_grade = Emp_grade;
    }

    public boolean equals(Object obj) {
        Employee e2 = (Employee) obj;
        return this.Emp_sal == e2.Emp_sal; // Salary same-a?
    }

    public static void main(String[] args) {
        Employee e1 = new Employee(101, 10000.8, 'A');
        Employee e2 = new Employee(102, 10000.8, 'B');

        if (e1.equals(e2)) {
            System.out.println("Same Same");
        } else {
            System.out.println("Different Different");
        }
    }
}