package throws_problem;

class AgeException extends Exception {
    String msg;

    AgeException(String msg) {
        this.msg = msg;
    }

    public String getMsg() {
        return msg;
    }
}

class Shopping1 {
    static void verifyAge(int age) throws AgeException { 
        if (age >= 18) {
            System.out.println("Purchase Allowed");
        } else {
            throw new AgeException("Purchase Not Allowed");
        }
    }
}

public class Customer_age {
    public static void main(String[] args) {
        try {
            Shopping1.verifyAge(16);
        } catch (AgeException a) {
            System.out.println(a.getMsg());
        }
    }
}
