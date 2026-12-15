package Abstraction;

interface Movies {
    void watch();
}

class Comedy implements Movies {
    public void watch() {
        System.out.println("Comedy movie");
    }
}

class Romantic implements Movies {
    public void watch() {
        System.out.println("Romantic movie");
    }
}

class Action implements Movies {
    public void watch() {
        System.out.println("Action movie");
    }
}

class Stimulator4 {
    static void ansim(Movies m) {
        m.watch();
    }
}

public class Main4 {
    public static void main(String[] args) {
        Comedy c1 = new Comedy();
        Romantic r1 = new Romantic();
        Action a1 = new Action();

        Stimulator4.ansim(c1);
        Stimulator4.ansim(r1);
        Stimulator4.ansim(a1);
    }
}