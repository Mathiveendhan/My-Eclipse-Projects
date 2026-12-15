package Wrapper_class_boxing_unboxing;

import java.util.ArrayList;

public class Cloth {
    String cloth_col;
    int cloth_cost;
    char cloth_size;

    public Cloth(String cloth_col, int cloth_cost, char cloth_size) {
        this.cloth_col = cloth_col;
        this.cloth_cost = cloth_cost;
        this.cloth_size = cloth_size;
    }

    public String toString() {
        return "Cloth (cloth_col = " + cloth_col + ", cloth_cost = " + cloth_cost + ", cloth_size = " + cloth_size + ")";
    }

    public static void main(String[] args) {
        ArrayList<Cloth> c1 = new ArrayList<Cloth>();
        c1.add(new Cloth("Black", 500, 'M'));
        c1.add(new Cloth("Pink", 1000, 'S'));

        for(int i = 0; i < c1.size(); i++) {
            System.out.println(c1.get(i));
        }
    }
}