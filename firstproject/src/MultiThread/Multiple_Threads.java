package MultiThread;

public class Multiple_Threads extends hellothread1 implements Runnable {

	public void run() {
		System.out.println("thread2");
		System.out.println(Thread.currentThread());

	}

	public static void main(String[] args) {

		Multiple_Threads mt = new Multiple_Threads();
		hellothread1 ht = new hellothread1();

		Thread t1 = new Thread(mt);
		Thread t2 = new Thread(ht);
		System.out.println(Thread.currentThread());
		t1.start();
		t2.start();

	}
}

class hellothread1 implements Runnable {

	@Override
	public void run() {
		System.out.println("thread1");
		System.out.println(Thread.currentThread());

	}

}
