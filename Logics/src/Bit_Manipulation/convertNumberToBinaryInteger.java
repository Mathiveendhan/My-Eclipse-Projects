package Bit_Manipulation;

public class convertNumberToBinaryInteger {
	public static void main(String[] args) {
		int n = 8;
		String str = "";
		while (n != 0) {
			int r = n % 2;
			str = r + str;
			n = n / 2;
		}
		System.out.println(str);
	}
}
