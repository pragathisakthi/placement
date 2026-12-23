package stringrelated;
import java.util.*;

public class removeexceptalphabet {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string");
		String s=sc.nextLine();
		s= s.replaceAll("[!@#$%^&*()0-9]","");
		System.out.println(s);
	}

}
