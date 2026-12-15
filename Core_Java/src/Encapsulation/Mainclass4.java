package Encapsulation;

class WhatsApp {
	private String status = "Available";

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
}

public class Mainclass4 {
	public static void main(String[] args) {
		WhatsApp w = new WhatsApp();

		System.out.println(w.getStatus());

		w.setStatus("Busy");

		System.out.println(w.getStatus());
	}
}