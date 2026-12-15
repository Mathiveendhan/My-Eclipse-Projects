package Abstraction;

interface LG {
    void select();
}

class Mobile implements LG {
    public void select() {
        System.out.println("Mobile varieties");
    }
}

class Refrigerator implements LG {
    public void select() {
        System.out.println("Refrigerator varieties");
    }
}

class Television implements LG {
    public void select() {
        System.out.println("TV varieties");
    }
}

class Stimulator1 {
    static void ansim(LG l) {
        l.select();
    }
}

public class Main1 {
    public static void main(String[] args) {
        Mobile m1 = new Mobile();
        Refrigerator r1 = new Refrigerator();
        Television t1 = new Television();

        Stimulator1.ansim(m1);
        Stimulator1.ansim(r1);
        Stimulator1.ansim(t1);
    }
}
