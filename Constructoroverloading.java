package methods;
import java.util.*;
class Stude{
	int id;
	String name;
	int marks;
	Stude(){
		id=0;
		name="Unknown";
		marks=0;
	}
	Stude(int i,String n) {
		id=i;
		name=n;
		marks=0;
	}
	Stude(int i,String n, int m) {
		id=i;
		name=n;
		marks=m;
	}
	void display() {
		System.out.println("ID: " +id);
		System.out.println("Name: "+name);
		System.out.println("Marks: "+marks);
		System.out.println();
		
	}
}	

public class Constructoroverloading {

	public static void main(String[] args) {
		Stude s1=new Stude();
		Stude s2=new Stude(102,"Anu");
		Stude s3=new Stude(101,"Abi",05);
		s1.display();
		s2.display();
		s3.display();
		
		

	}

}
           