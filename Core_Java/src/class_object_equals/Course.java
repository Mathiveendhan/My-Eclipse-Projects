package class_object_equals;

public class Course {
    String course_name;
    String Univ_name;
    double cost;

    Course(String course_name, String Univ_name, double cost) {
        this.course_name = course_name;
        this.Univ_name = Univ_name;
        this.cost = cost;
    }

    public boolean equals(Object obj) {
        Course c2 = (Course) obj;
        return this.Univ_name.equals(c2.Univ_name);
    }

    public static void main(String[] args) {
        Course c1 = new Course("MCA", "Banglore", 300000.8);
        Course c2 = new Course("BCA", "Mysore", 10000.8);

        if (c1.equals(c2)) {
            System.out.println("Same Same");
        } else {
            System.out.println("Different Different");
        }
    }
}