package lifeCycle_Of_Threads;

public class Runnable {
	public static void main(String[] args) {
		Thread t1 = new Thread(() -> {
			while (true) {

			}
		});
		t1.start();
		System.out.println(t1.getState());
	}
}
