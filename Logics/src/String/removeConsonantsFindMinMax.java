package String;

public class removeConsonantsFindMinMax {
	public static void main(String[] args) {
		String str = "Java is programming language";
		String s1 = str.replaceAll("[^aieou ]", "");
		String[] s = s1.split(" ");
		int max = 0, min = 100;
		String maxS = "", minS = "";
		for (String a : s) {
			if (max < a.length()) {
				max = a.length();
				maxS = a;
			}
			if (min > a.length()) {
				min = a.length();
				minS = a;
			}
		}
		System.out.println("max-" + maxS);

		System.out.println("min-" + minS);
	}
}
