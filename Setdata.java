package methods;

public class Setdata {
	private int rollNo;
	private String name;
	public void setData(int r,String n) {
		rollNo=r;
		name=n;
	}
	public void display() {
		System.out.println("Roll No:"+rollNo);
		System.out.println("Name:"+name);
	}

	public static void main(String[] args) {
		Student s=new Student();
		s.setData(101, "Abi");
		s.display();
		
		

	}

}
