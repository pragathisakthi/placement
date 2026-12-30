package methods;
import java.util.*;
class Student{
	int id;
	String name;
	Student() {
		id=101;
		name="Abi";
		System.out.println("Constructor called")
				
	}
	void display() {
		System.out.println(id);
		System.out.println(name);
	}
}

public class Consructor { // clz name object name constructor name all are same
	public static void main(String[] args) {
		Student s1=new Student();
		s1.display();
		
	}

}
