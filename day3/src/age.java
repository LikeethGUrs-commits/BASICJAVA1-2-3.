import java.util.Scanner;

public class age {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int pin;

        do {
            System.out.println("Enter the required PIN: ");
            pin = sc.nextInt();

            if (pin != 1231) {
                System.out.println("Wrong PIN, try again!");
            }


        } while (pin != 1231);
        System.out.println("PIN correct. You can login!");
    }
}
