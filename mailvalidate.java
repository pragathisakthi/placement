
package stringbuilder;

import java.util.*;

public class mailvalidate {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter email id:");
        String email = sc.nextLine();

        if (email.matches("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}")) {

            System.out.println("Valid mailid");

        } else {

            System.out.println("Invalid mailid");
        }

        sc.close();
    }
}
