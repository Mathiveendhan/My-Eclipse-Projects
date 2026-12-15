package class_object_equals;

public class Home {
    String home_name;
    double cost;
    String home_col;

    Home(String home_name, double cost, String home_col) {
        this.home_name = home_name;
        this.cost = cost;
        this.home_col = home_col;
    }

    public boolean equals(Object obj) {
        Home h2 = (Home) obj;
        return this.home_name.equals(h2.home_name);
    }

    public static void main(String[] args) {
        Home h1 = new Home("Anugraha", 800000.76, "White");
        Home h2 = new Home("Sai palace", 8880000.8, "Cream");

        if (h1.equals(h2)) {
            System.out.println("Same Same");
        } else {
            System.out.println("Different Different");
        }
    }
}