import java.util.Scanner;

public class corr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        int pin ;


        do {
            System.out.print("Enter the username of the student: ");
            String un = sc.next();

            System.out.println("Enter the required Password: ");
            pin = sc.nextInt();

            if (un.equals("akash") && pin == 123) {
                System.out.println("Wrong Password, try again!");
            }


        } while (pin != 123);
        System.out.println("Password correct. You can login!");
    }
}
