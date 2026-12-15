package Wrapper_class_boxing_unboxing;

import java.util.ArrayList;

public class Laptop {
    String lapt_name;
    double lapt_cost;
    String lapt_brand;

    public Laptop(String lapt_name, double lapt_cost, String lapt_brand) {
        this.lapt_name = lapt_name;
        this.lapt_cost = lapt_cost;
        this.lapt_brand = lapt_brand;
    }

    public String toString() {
        return "Laptop (Lapt_name = " + lapt_name + ", lapt_cost = " + lapt_cost + ", lapt_brand = " + lapt_brand + ")";
    }

    public static void main(String[] args) {
        ArrayList<Laptop> l1 = new ArrayList<Laptop>();
        // KELAGADE VALUES NINNA NOTEBOOK NALLI IRUVA VALUES HAAKU
        l1.add(new Laptop("Inspiron", 50000.0, "Dell"));
        l1.add(new Laptop("Pavilion", 60000.0, "HP"));

        for(int i = 0; i < l1.size(); i++) {
            System.out.println(l1.get(i));
        }
    }
}