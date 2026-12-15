package Numbers;

public class swap_twoNumbers {

    // 1. Using a temporary variable
    static int[] usingTemp(int a, int b) {
        int temp = a;
        a = b;
        b = temp;

        return new int[]{a, b};
    }

    // 2. Using XOR
    static int[] usingXOR(int a, int b) {
        a = a ^ b;
        b = a ^ b;
        a = a ^ b;

        return new int[]{a, b};
    }

    // 3. Using addition and subtraction
    static int[] usingAddSub(int a, int b) {
        a = a + b;
        b = a - b;
        a = a - b;

        return new int[]{a, b};
    }

    // 4. Using multiplication and division
    static int[] usingMulDiv(int a, int b) {

        a = a * b;
        b = a / b;
        a = a / b;

        return new int[]{a, b};
    }

    public static void main(String[] args) {
        int a = 10, b = 20;
        int[] result;

        result = usingTemp(a, b);
        System.out.println("Using Temp: "
                + result[0] + " " + result[1]);

        result = usingXOR(a, b);
        System.out.println("Using XOR: "
                + result[0] + " " + result[1]);

        result = usingAddSub(a, b);
        System.out.println("Using + and -: "
                + result[0] + " " + result[1]);

        result = usingMulDiv(a, b);
        System.out.println("Using * and /: "
                + result[0] + " " + result[1]);
    }
}
