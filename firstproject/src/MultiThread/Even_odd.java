package MultiThread;
class odd extends Thread{
	
	@Override
	public void run() {
		for(int i=0;i<10;i++) {
			if(int i%=2) {
				System.out.println(i);
			}
		
		}
	}
	class even extends Thread{
		for(int i=0;i<20;i++) {
			
		}
	}
}
public class Even_odd {

	public static void main(String[] args) {
		
		odd o1=new odd();
		o1.start();
		
		even e1=new even();
		e1.start();
		
	}

}
