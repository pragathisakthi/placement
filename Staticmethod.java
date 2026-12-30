package methods;
class Student3{
	static String college="kite";
	static void displayCollege() {
		System.out.println(college);
	}
	
	}

public class Staticmethod {

	public static void main(String[] args) {
		System.out.println(Student3.college);
		Student3.displayCollege();
		

	}

}
