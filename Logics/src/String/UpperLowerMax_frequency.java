package String;

public class UpperLowerMax_frequency {
	public static void main(String[] args) {
		String str = "ProGaRMMing LanGuAGe";
		int[] arr = new int[127];
		for (char c1 : str.toCharArray()) {
			arr[c1]++;
		}
		System.out.println("UpperCase:");
		for (int i = 65; i < 91; i++) {
			if (arr[i] != 0) {
				System.out.println((char) i + ":" + arr[i]);
			}
		}
		System.out.println("LowerCase:");
		for (int i = 97; i < 122; i++) {
			if (arr[i] != 0) {
				System.out.println((char) i + ":" + arr[i]);
			}
		}
		int max = 0;
		char ch = ' ';
		System.out.println("Max frequency:");
		for (int i = 0; i < 127; i++) {
			if (max < arr[i]) {
				max = arr[i];
				ch = (char) i;
			}
		}
		System.out.println(ch + ":" + max);
	}
}
