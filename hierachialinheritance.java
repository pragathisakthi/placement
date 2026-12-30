package pakage1;
class Animalll{
	void eat() {
		System.out.println("Eating");
	}
}
class Doggg extends Animal {
	void barks() {
		System.out.println("Barking");
	}
	
}
class Cat extends Animal{
	void meow() {
		System.out.println("Meow");
	}
}

public class hierachialinheritance {

	public static void main(String[] args) {
		Cat c=new Cat();
		c.eat();
		c.meow();
		Doggg d1=new Doggg();
		d1.eat();
		d1.barks();
		
		

	}

}
