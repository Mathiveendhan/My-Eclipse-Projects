package throws_problem;

class RechargeException extends Exception {
    String msg;

    RechargeException(String msg) {
        this.msg = msg;
    }

    public String getMsg() {
        return msg;
    }
}

class Recharge {
    static int balance = 50;

    static void recharge(int amount)
            throws RechargeException {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Recharge Successful");
            System.out.println("Remaining Balance: " + balance);
        } else {
            throw new RechargeException("Insufficient Balance");
        }
    }
}


public class Customer_recharge {
    public static void main(String[] args) {
        try {
            Recharge.recharge(100);
        } catch (RechargeException r) {
            System.out.println(r.getMsg());
        }
    }
}