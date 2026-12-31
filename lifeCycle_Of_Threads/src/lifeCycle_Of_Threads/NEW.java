package lifeCycle_Of_Threads;

public class NEW {
	public static void main(String[] args) {
		Thread t1 = new Thread(() -> {
			System.out.println("task 1 executed");
		});

		System.out.println(t1.getState());

//	t1.start();
	}
}
