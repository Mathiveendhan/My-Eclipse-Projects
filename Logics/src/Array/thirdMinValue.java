package Array;

public class thirdMinValue {
	public static void main(String[] args) {
		int[] arr = { 3, 2, 6, 5, 1, 4, 9 };
		int min1 = arr[0], min2 = arr[0], min3 = arr[0];
		for (int i : arr) {
			if (i < min1) {
				min3 = min2;
				min2 = min1;
				min1 = i;
			} else if (i < min2) {
				min3 = min2;
				min2 = i;
			} else if (i < min3) {
				min3 = i;
			}
		}
		System.out.println("max 3rd value is " + min3);
	}
}
