package Interface;

interface  Calculator {
	
	  void add(int a, int b);
	  
	}


abstract class mycalculator implements Calculator{
	
	@Override
	public void add(int a, int b) {
	int sum = a+b;
	System.out.println(sum);
	}

	
	
}
