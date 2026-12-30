package methods;
import java.util.*;
class Stud{
	int id;
	String name;
	Stud(int i,String n){
		id=i;
		name=n;
		
	}
	void display() {
		System.out.println("ID:"+id);
		System.out.println("Name:"+name);
	}
	
}

public class Paramatarizedcontructor {
	public static void main(String[] args) {
		Stud s1=new Stud(101,"Arun");
		Stud s2=new Stud(102,"Anu");
		Stud s3=new Stud(103,"Abi");
		s1.display();
		s2.display();
		s3.display();
		
		
	}

}
