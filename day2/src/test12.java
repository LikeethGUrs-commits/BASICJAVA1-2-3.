import java.util.Scanner;

public class test12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the marks of the student: ");
        int marks = sc.nextInt();

        if (marks >= 85) {
            System.out.println("Eligible to get scholarship");
        }
        else {
            System.out.print("Enter the income of the family: ");
            float income = sc.nextFloat();

            if (marks >= 70 && income <= 70000) {
                System.out.println("Eligible to get scholarship");
            } else {
                System.out.println("Not Eligible to get scholarship");
            }
        }

        sc.close();
    }
}