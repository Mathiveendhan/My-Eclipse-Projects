package Wrapper_class_boxing_unboxing;

import java.util.ArrayList;

public class Home {
    String home_name;
    double home_cost;
    String home_col;

    public Home(String home_name, double home_cost, String home_col) {
        this.home_name = home_name;
        this.home_cost = home_cost;
        this.home_col = home_col;
    }

    public String toString() {
        return "Home (home_name = " + home_name + ", home_cost = " + home_cost + ", home_col = " + home_col + ")";
    }

    public static void main(String[] args) {
        ArrayList<Home> h1 = new ArrayList<Home>();
        h1.add(new Home("Anugraha", 3000000.76, "White"));
        h1.add(new Home("Samrudhi", 3000000.86, "Blue"));

        for(int i = 0; i < h1.size(); i++) {
            System.out.println(h1.get(i));
        }
    }
}
