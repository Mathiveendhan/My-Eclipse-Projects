package throws_problem;

class Stock extends Exception {
    String msg;

    Stock(String msg) {
        this.msg = msg;
    }

    public String getMsg() {
        return msg;
    }
}

class Shopping {
    static int availableStock = 5;

    static void order(int quantity) throws Stock {
        if (quantity <= availableStock) {
            System.out.println("Order Placed Successfully");
        } else {
            throw new Stock("Product Out of Stock");
        }
    }
}

public class Customer_stock {
    public static void main(String[] args) {
        try {
            Shopping.order(10);
        } catch (Stock s) {
            System.out.println(s.getMsg());
        }
    }
}