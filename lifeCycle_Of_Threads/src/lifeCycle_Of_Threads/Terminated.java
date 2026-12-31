package lifeCycle_Of_Threads;

public class Terminated {
	public static void main(String[] args) throws InterruptedException {
		Thread t1 = new Thread(() -> {
			System.out.println("task 1 executed");
		});
		t1.start();
		Thread.sleep(1000);
		System.out.println(t1.getState());
	}
}
