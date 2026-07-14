import java.util.Scanner;

public class ageask {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int age;

        do {
            System.out.println("Enter the required age: ");
            age = sc.nextInt();

            if (age <= 0) {
                System.out.println("Wrong age, try again!");
            }


        } while (age <= 0);
        System.out.println(" correct. You can login!");
    }
}
