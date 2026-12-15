package Wrapper_class_boxing_unboxing;

import java.util.ArrayList;

public class Car {
    double car_cost;
    String car_name;
    String car_type;

    public Car(double car_cost, String car_name, String car_type) {
        this.car_cost = car_cost;
        this.car_name = car_name;
        this.car_type = car_type;
    }

    public String toString() {
        return "Car (car_cost = " + car_cost + ", car_name = " + car_name + ", car_type = " + car_type + ")";
    }

    public static void main(String[] args) {
        ArrayList<Car> c1 = new ArrayList<Car>();
        c1.add(new Car(1800000.76, "Thar", "Petrol"));
        c1.add(new Car(1700000.76, "Thar", "Petrol"));

        for(int i = 0; i < c1.size(); i++) {
            System.out.println(c1.get(i));
        }
    }
}
