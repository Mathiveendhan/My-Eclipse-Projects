package Abstraction;

interface Mobiles {
    void features();
}

class Vivo implements Mobiles {
    public void features() {
        System.out.println("Vivo mobile");
    }
}

class Oppo implements Mobiles {
    public void features() {
        System.out.println("Oppo mobile");
    }
}

class Redmi implements Mobiles {
    public void features() {
        System.out.println("Redmi mobile");
    }
}

class Stimulator3 {
    static void ansim(Mobiles m) {
        m.features();
    }
}

public class Main3 {
    public static void main(String[] args) {
        Vivo v1 = new Vivo();
        Oppo o1 = new Oppo();
        Redmi r1 = new Redmi();

        Stimulator3.ansim(v1);
        Stimulator3.ansim(o1);
        Stimulator3.ansim(r1);
    }
}