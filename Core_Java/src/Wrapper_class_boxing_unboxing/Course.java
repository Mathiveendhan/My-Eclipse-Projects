package Wrapper_class_boxing_unboxing;

import java.util.ArrayList;

public class Course {
    String course_name;
    String Univ_name;
    double cost;

    public Course(String course_name, String Univ_name, double cost) {
        this.course_name = course_name;
        this.Univ_name = Univ_name;
        this.cost = cost;
    }

    public String toString() {
        return "Course (course_name = " + course_name + ", Univ_name = " + Univ_name + ", cost = " + cost + ")";
    }

    public static void main(String[] args) {
        ArrayList<Course> c1 = new ArrayList<Course>();
        c1.add(new Course("MCA", "Mysore", 500000.76));
        c1.add(new Course("BCA", "Banglore", 30000.86));

        for(int i = 0; i < c1.size(); i++) {
            System.out.println(c1.get(i));
        }
    }
}
