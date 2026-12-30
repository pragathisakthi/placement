package pakage1;
class Person{
	String name;
	int age;
	Person(String name,int age){
		this.name=name;
		this.age=age;
	}
	
}
class Employee extends Person{
	int employee_id;
	double salary;
	Employee(String name, int age, int employee_id, double salary){
		super (name,age);
		this.employee_id=employee_id;
		this.salary=salary;
	}
	
	
}
class Manager extends Employee{
	String dept;
	Manager(String name, int age, int employee_id, double salary,String dept){
		super(name,age,employee_id,salary);
		this.dept=dept;
	}
	void display() {
		System.out.println("Name:"+name);
		System.out.println("Age:"+age);
		System.out.println("Employee ID:"+employee_id);
		System.out.println("Salary:" +salary);
		System.out.println("Department:" +dept);
		
	}
	
	
}

public class Realtimeproject {

	public static void main(String[] args) {
		Manager m =new Manager("Pragathi",20,7788,20000,"IT");
		m.display();
		
		
		

	}

}
