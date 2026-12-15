package String;

public class remove_doubleSpaces {
	public static void main(String[] args) {
		String s="hi hello  how  are  you";
		System.out.println(s.replaceAll("  ", " "));
	}
}
