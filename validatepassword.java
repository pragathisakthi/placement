
package stringbuilder;

import java.util.*;

public class validatepassword {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Password:");
        String password = sc.nextLine();

        if (password.matches("(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[@#$%^&+!=]).{8,}")) {

            System.out.println("Valid Password");

        } else {

            System.out.println("Invalid Password");
        }

        sc.close();
    }
}
