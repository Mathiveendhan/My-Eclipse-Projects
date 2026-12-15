package Encapsulation;

class YouTube {
	private String channel = "Java Learning";

	public String getChannel() {
		return channel;
	}

	public void setChannel(String channel) {
		this.channel = channel;
	}
}

public class Mainclass5 {
	public static void main(String[] args) {
		YouTube y = new YouTube();

		System.out.println(y.getChannel());

		y.setChannel("Java World");

		System.out.println(y.getChannel());
	}
}