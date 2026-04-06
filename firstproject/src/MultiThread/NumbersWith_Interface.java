package MultiThread;


public class NumbersWith_Interface implements Runnable{

	@Override
	public void run() {
		for(int i=0;i<=10;i++) {
			System.out.println(i);
			
		}
		
	}

	public static void main(String[] args) {
		NumbersWith_Interface ni=new NumbersWith_Interface();
		Thread t1=new Thread(ni);
		
		t1.start();
	}

	

}
