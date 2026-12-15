package Abstraction;

interface Amazon {
    void buy();
}

class MobilePhone implements Amazon {
    public void buy() {
        System.out.println("Various mobile brands");
    }
}

class Shoe implements Amazon {
    public void buy() {
        System.out.println("Types of shoes");
    }
}

class Dress implements Amazon {
    public void buy() {
        System.out.println("Various dresses");
    }
}

class Stimulator2 {
    static void ansim(Amazon a) {
        a.buy();
    }
}

public class Main2 {
    public static void main(String[] args) {
        MobilePhone m1 = new MobilePhone();
        Shoe s1 = new Shoe();
        Dress d1 = new Dress();

        Stimulator2.ansim(m1);
        Stimulator2.ansim(s1);
        Stimulator2.ansim(d1);
    }
}