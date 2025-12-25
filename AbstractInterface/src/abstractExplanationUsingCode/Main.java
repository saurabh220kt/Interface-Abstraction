package abstractExplanationUsingCode;

public class Main {

	public static void main(String[] args) {

		Dog myDog = new Dog(null); //Instantiate the concrete subclass
		myDog.makeSound();     //Calls the sublass's implementation of the abstract method
		myDog.sleep();         //Calls the inherited concrete method
		
	}

}
