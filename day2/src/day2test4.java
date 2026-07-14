import java.util.Scanner;
public class day2test4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number 1 : ");
        int number1 = sc.nextInt();
        System.out.print("Enter number 2 : ");
        int number2 = sc.nextInt();
        sc.nextLine();
        int  a = number1+number2;
        int  b = number1-number2;
        int  c = number1/number2;
        float d = number1*number2;
        System.out.println("the sum of is ; "+a);
        System.out.println("the diffrebce of is ; "+b);
        System.out.println("the product of is ; "+c);
        System.out.println("the quiont of is ; "+d);


    }
}