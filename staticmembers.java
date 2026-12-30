package methods;
class Student1{
	int rollNo;
	String name;
	static String college="Kite";// static is used for common thing
	Student1(int rollNo,String name) {
		this.rollNo=rollNo;
		this.name=name;
	}
	void display() {
		System.out.println(rollNo);
		System.out.println(name);
		System.out.println(college);
	}
}

public class staticmembers {
	 public static void main(String[] args) {
		 Student1 s1=new Student1(2,"Priya");
		 Student1 s2=new Student1(3,"Abi");
	     s1.display();
	     s2.display();
		 
	 }

}
