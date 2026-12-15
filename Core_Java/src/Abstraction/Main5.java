package Abstraction;

interface Trains {
    void travel();
}

class First implements Trains {
    public void travel() {
        System.out.println("First class");
    }
}

class Sleeper implements Trains {
    public void travel() {
        System.out.println("Sleeper class");
    }
}

class Second implements Trains {
    public void travel() {
        System.out.println("Second class");
    }
}

class Stimulator5 {
    static void ansim(Trains t) {
        t.travel();
    }
}

public class Main5 {
    public static void main(String[] args) {
        First f1 = new First();
        Sleeper s1 = new Sleeper();
        Second s2 = new Second();

        Stimulator5.ansim(f1);
        Stimulator5.ansim(s1);
        Stimulator5.ansim(s2);
    }
}