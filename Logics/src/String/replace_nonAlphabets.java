package String;

public class replace_nonAlphabets {
	public static void main(String[] args) {
		String s="hi123456789 hello how 1234are%&* you@#$%";
		System.out.println(s.replaceAll("[^a-zA-z ]", ""));
	}
}
