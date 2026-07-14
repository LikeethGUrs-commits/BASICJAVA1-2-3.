import java.util.Scanner;
public class day2test6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.print("Enter first number: ");
        float a = sc.nextInt();

        System.out.print("Enter second number: ");
        float b = sc.nextInt();

        System.out.print("Enter third number: ");
        float c = sc.nextInt();

        System.out.print("Enter third number: ");
        float d = sc.nextInt();
        float result = a / b * c/d;
        System.out.println("the resule of the expression : "+result);




    }
}