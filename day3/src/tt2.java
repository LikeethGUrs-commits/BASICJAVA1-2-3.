import java.util.Scanner;
public class tt2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number : ");
        int day = sc.nextInt();

        int i = 1;


        while (i <= 10) {
            System.out.println(day + " x " + i + " = " + (day * i));
            i++;
        }
    }
}
