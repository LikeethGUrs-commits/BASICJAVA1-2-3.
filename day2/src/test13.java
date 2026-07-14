import java.util.Scanner;

public class test13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String un1 = "4AI23CD099";
        String ps1 = "ROy123";

        System.out.print("Enter the username of the student: ");
        String un = sc.next();

        System.out.print("Enter the password of the student: ");
        String ps = sc.next();

        if (un.equals(un1) && ps.equals(ps1)) {
            System.out.println("Login successful");
        } else {
            System.out.println("Login failed");
        }

        sc.close();
    }
}