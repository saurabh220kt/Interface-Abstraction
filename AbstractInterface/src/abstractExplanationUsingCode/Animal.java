package abstractExplanationUsingCode;

public abstract class Animal {   //Abstract class
	
	//An abstract class is a class that cannot be instantiated (you can’t create an object of it directly). 
	//It is meant to be inherited by other classes. An abstract class can have:
	//-> Abstract methods (methods without a body)
	//-> Concrete methods (methods with a body)
	//Abstract classes help achieve abstraction (hiding implementation details).
	
	//Instance variable
	private String cat;
	
	//Abstract method(No body)
	abstract void makeSound();
	
	//Constructor
	public Animal(String cat) {
		this.cat = cat;
	}
	
	//Concrete method (Has body)
	void sleep() {
		System.out.println("The animal is sleeping..!!!");
	}
	
	
}
