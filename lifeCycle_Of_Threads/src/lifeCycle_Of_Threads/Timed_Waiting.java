package lifeCycle_Of_Threads;

public class Timed_Waiting {
	public static void main(String[] args) throws InterruptedException {
		Thread t1 = new Thread(() -> {
			try {
				Thread.sleep(5000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		});
		t1.start();
		Thread.sleep(1000); // if this line not here,the main thread may check t1's state before t1 gets a
							// chance to execute its sleep(5000) statement.
		System.out.println(t1.getState());
	}
}
