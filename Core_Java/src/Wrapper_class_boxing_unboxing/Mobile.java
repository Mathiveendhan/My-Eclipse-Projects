package Wrapper_class_boxing_unboxing;

import java.util.ArrayList;

public class Mobile {
    double Mob_cost;
    String Mob_name;
    String Mob_colour;

    public Mobile(double Mob_cost, String Mob_name, String Mob_colour) {
        this.Mob_cost = Mob_cost;
        this.Mob_name = Mob_name;
        this.Mob_colour = Mob_colour;
    }

    public String toString() {
        return "Mobile (Mob_cost = " + Mob_cost + ", Mob_name = " + Mob_name + ", Mob_colour = " + Mob_colour + ")";
    }

    public static void main(String[] args) {
        ArrayList<Mobile> e1 = new ArrayList<Mobile>();
        e1.add(new Mobile(40000.56, "Redmi", "Black"));
        e1.add(new Mobile(40000.56, "Redmi", "Blue"));

        for(int i = 0; i < e1.size(); i++) {
            System.out.println(e1.get(i));
        }
    }
}
