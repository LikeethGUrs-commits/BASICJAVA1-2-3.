import java.util.Scanner;

public class test10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Program 1: Compare two numbers
        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        if (a > b) {
            System.out.println("First number is greater");
        } else if (a < b) {
            System.out.println("Second number is greater");
        } else {
            System.out.println("Both numbers are equal");
        }

        System.out.println(".............................");

        // Program 2: Positive / Negative / Zero
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num > 0) {
            System.out.println("Positive number");
        } else if (num < 0) {
            System.out.println("Negative number");
        } else {
            System.out.println("Number is Zero");
        }

        System.out.println(".............................");

        // Program 3: Check range 1 to 200
        System.out.print("Enter a number (1 to 200 check): ");
        int num2 = sc.nextInt();

        if (num2 >= 1 && num2 <= 200) {
            System.out.println("true");
        } else {
            System.out.println("false");
        }

        sc.close();
    }
}