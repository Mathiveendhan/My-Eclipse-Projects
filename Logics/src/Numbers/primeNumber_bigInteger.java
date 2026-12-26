package Numbers;

import java.util.Arrays;

public class primeNumber_bigInteger {
	public static void main(String[] args) {
		int range = 27;
		boolean[] arr = new boolean[range + 1];
		Arrays.fill(arr, true);
		for (int i = 2; i * i <= range; i++) {
			//if (i % 2 != 0 && arr[i]) {
				for (int j = i * i; j <= range; j = j + i) {
					if (arr[j]) {
						arr[j] = false;
					}
				}
			//}
		}

		for (int i = 2; i <= range; i++) {
			if (arr[i]) {
				System.out.print(i + " ");
			}

		}
	}
}
