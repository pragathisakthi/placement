package methods;
import java.util.*;
class Student{
	int id;
	String name;
	
}

public class Objectidentity {
	public static void main(String[] args) {
		Student s1=new Student();
		Student s2=new Student();
		s1.id=101;
		s2.name="Anu";
		s2.id=101;
		s2.name="Anu";
		System.out.println(s1==s2);
		
	}

}
