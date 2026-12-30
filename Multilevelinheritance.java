package pakage1;
class Animall{
	void eat() {
		System.out.println("Eating");
	}
	
}
class Dog1 extends Animall{
	void barks() {
		System.out.println("Barking");
	}
	
	
}
class Puppy extends Dog1{
	void weep() {
		System.out.println("Weeping");
	}
	
}

public class Multilevelinheritance {

	public static void main(String[] args) {
		Puppy p=new Puppy();
		p.eat();
		p.barks();
		p.weep();
		
	
	}

}
