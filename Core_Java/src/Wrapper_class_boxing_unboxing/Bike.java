package Wrapper_class_boxing_unboxing;

import java.util.ArrayList;

public class Bike {
    double bike_cost;
    String bike_brand;
    String bike_col;

    public Bike(double bike_cost, String bike_brand, String bike_col) {
        this.bike_cost = bike_cost;
        this.bike_brand = bike_brand;
        this.bike_col = bike_col;
    }

    public String toString() {
        return "Bike (bike_cost = " + bike_cost + ", bike_brand = " + bike_brand + ", bike_col = " + bike_col + ")";
    }

    public static void main(String[] args) {
        ArrayList<Bike> b1 = new ArrayList<Bike>();
        // KELAGADE VALUES NINNA NOTEBOOK NALLI IRUVA VALUES HAAKU
        b1.add(new Bike(150000.0, "Royal Enfield", "Black"));
        b1.add(new Bike(120000.0, "Pulsar", "Red"));

        for(int i = 0; i < b1.size(); i++) {
            System.out.println(b1.get(i));
        }
    }
}
