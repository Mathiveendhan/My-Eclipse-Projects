package Array;

public class thirdMaxValue {
	public static void main(String[] args) {
		int[] arr = { 3, 2, 6, 5, 1, 4 };
		int max1 = 0, max2 = 0, max3 = 0;
		for (int i : arr) {
			if (i > max1) {
				max3 = max2;
				max2 = max1;
				max1 = i;
			} else if (i > max2) {
				max3 = max2;
				max2 = i;
			} else if (i > max3) {
				max3 = i;
			}
		}
		System.out.println("max 3rd value is " + max3);
	}
}
