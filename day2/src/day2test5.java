import java.util.Scanner;
public class day2test5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number 1 length : ");
        int number1 = sc.nextInt();
        System.out.print("Enter number 2 bredth : ");
        int number2 = sc.nextInt();
        sc.nextLine();
        System.out.println("the area of the rectangle : "+(number1*number2));
    }
}