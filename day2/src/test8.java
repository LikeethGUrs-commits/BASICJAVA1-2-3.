
    import java.util.Scanner;
    public class test8 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter first number: ");
            float u= sc.nextInt();

            System.out.print("Enter second number: ");
            float v= sc.nextInt();

            System.out.print("Enter third number: ");
            float a = sc.nextInt();
            double s = ((v*v)-(u*u))/(2*a);
            System.out.println("the result is : "+s);


        }
}