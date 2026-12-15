package String;

public class Extract_specialCharacters {
	public static void main(String[] args) {
		String s="hi3456 &^%$hello98765%^&* how5432@#$%^ are1234(*&^%$#@ !@#$%^&*()you7654";
		System.out.println(s.replaceAll("[^a-z0-9 ]", ""));
	}
}
