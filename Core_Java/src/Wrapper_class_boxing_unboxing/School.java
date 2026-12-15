package Wrapper_class_boxing_unboxing;

import java.util.ArrayList;

class School {
    String s_name;
    char s_grade;
    int s_strength;

    School(String s_name, char s_grade, int s_strength) {
        this.s_name = s_name;
        this.s_grade = s_grade;
        this.s_strength = s_strength;
    }

    public String toString() {
        return "School [s_name = " + s_name + ", s_grade = " + s_grade + ", s_strength = " + s_strength + "]";
    }

    public static void main(String[] args) {
        ArrayList<School> s1 = new ArrayList<School>();

        s1.add(new School("Mon", 'A', 1000));
        s1.add(new School("Pan", 'A', 1000));
        s1.add(new School("Ram", 'A', 1000));

        for (int i = 0; i < s1.size(); i++) {
            Object o1 = s1.get(i);
            School s = (School) o1;
            System.out.println(s);
        }
    }
}