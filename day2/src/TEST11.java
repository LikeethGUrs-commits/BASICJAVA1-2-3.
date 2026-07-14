import java.util.Scanner;

    public class TEST11 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter age: ");
            int age = sc.nextInt();

            System.out.print("Enter citizenship (true/false): ");
            boolean citizen = sc.nextBoolean();

            if (age >= 18 && citizen) {
                System.out.println("Eligible to vote");
            } else {
                System.out.println("Not eligible to vote");
            }

            sc.close();
        }
    }

