import java.util.Scanner;
public class test7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = 10;
        System.out.print("Enter a number: ");
        int  b = sc.nextInt();
        if (b>a) {
            System.out.println("the number is greater than 10");
        }else{
            System.out.println("the  number is lesser than 10");
        }

    }
}