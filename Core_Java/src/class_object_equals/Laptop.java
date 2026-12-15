package class_object_equals;

public class Laptop {
    String lapt_name;
    double lapt_cost;
    String lapt_brand;

    Laptop(String lapt_name, double lapt_cost, String lapt_brand) {
        this.lapt_name = lapt_name;
        this.lapt_cost = lapt_cost;
        this.lapt_brand = lapt_brand;
    }

    public boolean equals(Object obj) {
        Laptop l2 = (Laptop) obj;
        return this.lapt_brand.equals(l2.lapt_brand);
    }

    public static void main(String[] args) {
        Laptop l1 = new Laptop("Laptop", 35000.6, "Dell");
        Laptop l2 = new Laptop("Inspiron", 40000.8, "Dell");

        if (l1.equals(l2)) {
            System.out.println("Same Same");
        } else {
            System.out.println("Different Different");
        }
    }
}