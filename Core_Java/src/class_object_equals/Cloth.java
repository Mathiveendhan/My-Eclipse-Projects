package class_object_equals;

public class Cloth {
    String cloth_col;
    int cloth_cost;
    char cloth_size;

    Cloth(String cloth_col, int cloth_cost, char cloth_size) {
        this.cloth_col = cloth_col;
        this.cloth_cost = cloth_cost;
        this.cloth_size = cloth_size;
    }

    public boolean equals(Object obj) {
        Cloth c2 = (Cloth) obj;
        return this.cloth_size == c2.cloth_size;
    }

    public static void main(String[] args) {
        Cloth c1 = new Cloth("Black", 2000, 'M');
        Cloth c2 = new Cloth("Pink", 1500, 'S');

        if (c1.equals(c2)) {
            System.out.println("Same Same");
        } else {
            System.out.println("Different Different");
        }
    }
}