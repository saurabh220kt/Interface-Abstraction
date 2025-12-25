package interfaceExplanationUsingCode;

public class Main {

	public static void main(String[] args) {
		//Animal a = new Animal(); //You cannot create an object of an interface
		Animal a = new Dog(); // interface reference, it can also be Dog a = new Dog();
        a.makeSound();       // Output: Dog barks
    }


}
