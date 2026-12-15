package Numbers;

public class swap_threeNumbers {

    // 1. Using a temporary variable
    static int[] usingTemp(int a, int b, int c) {
        int temp = a;
        a = b;
        b = c;
        c = temp;

        return new int[]{a, b, c};
    }

    // 2. Using XOR
    static int[] usingXOR(int a, int b, int c) {
        a = a ^ b ^ c;
        b = a ^ b ^ c;
        c = a ^ b ^ c;
        a = a ^ b ^ c;

        return new int[]{a, b, c};
    }

    // 3. Using addition and subtraction
    static int[] usingAddSub(int a, int b, int c) {
        a = a + b + c;
        b = a - (b + c);
        c = a - (b + c);
        a = a - (b + c);

        return new int[]{a, b, c};
    }

    // 4. Using multiplication and division
    static int[] usingMulDiv(int a, int b, int c) {
       
        a = a * b * c;
        b = a / (b * c);
        c = a / (b * c);
        a = a / (b * c);

        return new int[]{a, b, c};
    }

    public static void main(String[] args) {
        int a = 10, b = 20, c = 30;
        int[] result;

        result = usingTemp(a, b, c);
        System.out.println("Using Temp: "
                + result[0] + " " + result[1] + " " + result[2]);

        result = usingXOR(a, b, c);
        System.out.println("Using XOR: "
                + result[0] + " " + result[1] + " " + result[2]);

        result = usingAddSub(a, b, c);
        System.out.println("Using + and -: "
                + result[0] + " " + result[1] + " " + result[2]);

        result = usingMulDiv(a, b, c);
        System.out.println("Using * and /: "
                + result[0] + " " + result[1] + " " + result[2]);
    }
}