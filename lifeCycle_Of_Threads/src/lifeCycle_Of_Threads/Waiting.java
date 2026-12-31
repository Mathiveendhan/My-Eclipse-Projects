package lifeCycle_Of_Threads;

public class Waiting {
	public static void main(String[] args) throws InterruptedException {
		Thread t1 = new Thread(() -> {
			try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		});

		t1.start();
		System.out.println("thread 1 is waiting...");
		t1.join();                                      // join() makes thread to wait until another thread finishes its execution
		System.out.println("thread 1 continous...");
		System.out.println(t1.getState());

	}
}
