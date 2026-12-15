package Array;

import java.util.Arrays;

public class sort_array_based_on_last_digit_using_bubble_sort {
	public static void main(String[] args) {
		int[] arr = { 23, 47, 82, 71, 65, 94 };
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length - 1 - i; j++) {
				if ((arr[j] % 10) > (arr[j + 1] % 10)) {
					int t = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = t;
				}
			}
		}
		System.out.println(Arrays.toString(arr));
	}
}
