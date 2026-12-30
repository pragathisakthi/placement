package methods;
import java.util.*;
class Car{
	String color="Blue";
	int speed =0;
	void accelarate() {
		speed =speed+20;
	}
	void brake() {
		speed=0;
	}
	void display() {
		System.out.println("Color:"+color);
		System.out.println("Spedd:"+speed);
	}
}

public class Example {
	public static void main(String[] args) {
		Car c1=new Car();
		c1.display();
		c1.accelarate();
		c1.display();
		c1.brake();
		c1.display();
		
		
		
	}

}
