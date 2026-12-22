package stringbuilder;

import java.util.regex.*;

public class regularexpression {
	public static void main(String[] args) {
		String s="Hello123";
		Pattern p=Pattern.compile("[0-9]+"); // store what value to be searched
		Matcher m=p.matcher(s); // check
		if(m.find()) {
			System.out.println("Number found:"+m.group());
			
		}
		
		
		
		
	}

}
