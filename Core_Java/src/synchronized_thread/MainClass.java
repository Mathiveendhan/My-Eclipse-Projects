package synchronized_thread;

class Songs {
	synchronized static void song1() {
		for (int i = 1; i <= 10; i++) {
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println("eno eno agidee");
		}
	}

	synchronized static void song2() {
		for (int i = 1; i <= 10; i++) {
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println("why this kolaveri di");
		}
	}
}

class Thread1 extends Thread {
	public void run() {
		Songs.song1();
	}
}

class Thread2 extends Thread {
	public void run() {
		Songs.song2();
	}
}

public class MainClass {
	public static void main(String[] args) {
		Thread1 t1 = new Thread1();
		Thread2 t2 = new Thread2();

		t1.start();
		t2.start();

	}
}
