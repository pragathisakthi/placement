package stringrelated;
import java.util.*;
import java.util.regex.*;

public class removebracketfromexpression {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string");
		String s=sc.nextLine();
		s=s.replaceAll("[(){}\\[\\]","");
		System.out.println(s);
	}

}
