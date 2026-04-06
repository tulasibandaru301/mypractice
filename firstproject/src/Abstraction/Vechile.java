package Abstraction;

 abstract public class Vechile {
	 abstract void start();
 
	
	
}
class Car extends Vechile {

	@Override
	void start() {
		System.out.println("car start with key");
		
	}
	
	
}
class Bike extends Vechile{
	@Override
	void start() {
		System.out.println("bike start with kick");
	
}
	
}