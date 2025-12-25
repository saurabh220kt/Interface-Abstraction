package abstractExplanationUsingCode;

public class Dog extends Animal{

	public Dog(String cat) {
		super(cat);
	}

	// Implementing the abstract method
	@Override
	void makeSound() {
		System.out.println("Dog barks..!!!");
		
	}
	
	

}
