package pakage1;
class Animal3{
	void eat() {
		System.out.println("Eating");
	}
	
}
class Dog3 extends Animal3{
	void barks() {
		System.out.println("Barking");
	}
	
}
class Cat3 extends Animal3{
	void meow() {
		System.out.println("Meow");
	}
	
}
class Puppy extends Dog3{
	void weep() {
		System.out.println("Weeping");
	}
	
}
public class hybridinheritance {

	public static void main(String[] args) {
		Puppy p = new Puppy();
		p.weep();
		p.barks();
		Cat3 c3=new Cat3();
		c3.meow();
		c3.eat();
		
		

	}

}
