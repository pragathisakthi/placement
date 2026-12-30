package pakage1;
class Animal{  //class
	//parent or super class
	void eat() { //method
		System.out.println("Animal is eating");
	}
	
}
class Dog extends Animal{ //child class or sub class
	void bark() {
		System.out.println("Dog is barking");
		
	}
	
	
}

public class Singleinheritance {

	public static void main(String[] args) {
		Dog d= new Dog(); //object
		d.eat();
		d.bark();
		
	}

}
