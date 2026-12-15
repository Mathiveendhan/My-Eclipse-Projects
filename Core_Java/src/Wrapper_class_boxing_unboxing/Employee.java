package Wrapper_class_boxing_unboxing;

import java.util.ArrayList;

public class Employee {
    String emp_name;
    int emp_id;
    double emp_sal;

    public Employee(String emp_name, int emp_id, double emp_sal) {
        this.emp_name = emp_name;
        this.emp_id = emp_id;
        this.emp_sal = emp_sal;
    }

    public String toString() {
        return "Employee [emp_name = " + emp_name + ", emp_id = " + emp_id + ", emp_sal = " + emp_sal + "]";
    }

    public static void main(String[] args) {
        ArrayList<Employee> l1 = new ArrayList<Employee>();
        l1.add(new Employee("Abdul", 101, 59950.50));
        l1.add(new Employee("Harsha", 102, 59950.50));
        l1.add(new Employee("Shiva", 103, 59950.50));

        for(int i = 0; i < l1.size(); i++) {
            Object o1 = l1.get(i);
            Employee e1 = (Employee) o1;
            System.out.println(e1);
        }
    }
}
