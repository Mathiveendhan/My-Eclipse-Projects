package Encapsulation;

class Instagram {
	private String pwd = "Insta@123";

	public String getPwd() {
		return pwd;
	}

	public void setPwd(String pwd) {
		this.pwd = pwd;
	}
}

public class Mainclass1 {
	public static void main(String[] args) {
		Instagram i = new Instagram();

		System.out.println(i.getPwd());

		i.setPwd("Insta@777");

		System.out.println(i.getPwd());
	}
}