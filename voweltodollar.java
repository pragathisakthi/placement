package stringbuilder;
import java.util.*;
import java.util.regex.*;

public class voweltodollar {
	public static void main(String[] args) {
		String s="Hello";
		String result=s.replaceAll("[aeiouAEIOU]","\\$");
		System.out.println(result);
	}

}
