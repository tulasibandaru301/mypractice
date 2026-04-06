package MultiThread;

class join1 extends Thread {

	public join1 j2;

	@Override
	public void run() {

		for (int i = 0; i < 10; i++) {
			System.out.println("join1:" + i);
		}
	}
}

class join2 extends Thread {
	@Override
	public void run() {
		for (int i = 10; i < 20; i++) {
			System.out.println("join2:" + i);
		}
	}

}

class join3 extends Thread {
	join1 j1;

	join2 j2;

	public join3(join1 j1, join2 j2) {
		this.j1 = j1;
		this.j2 = j2;

	}

	@Override
	public void run() {

		for (int i = 20; i < 30; i++) {
			if (i == 22) {

				try {
					j1.join();
					j2.join();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}

			System.out.println("join3:" + i);
		}

	}

}

public class Joins {

	public static void main(String[] args) {
		System.out.println("main method started...");

		Joins j = new Joins();

		join1 j1 = new join1();
		j1.start();

		join2 j2 = new join2();
		j2.start();

		join3 j3 = new join3(j1, j2);
		j3.start();

	}

}
