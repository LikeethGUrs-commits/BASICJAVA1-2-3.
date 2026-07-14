import java.util.Scanner;
public class day2test3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your full name: ");
        String name = sc.nextLine();
        sc.nextLine();
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        System.out.print("Enter height: ");
        double height = sc.nextDouble();
        sc.nextLine();
        System.out.println("the student : ");
        boolean stu = sc.nextBoolean();
        System.out.println("\n----- Student Details -----");
        System.out.println("Name    : " + name);
        System.out.println("Age     : " + age);
        System.out.println("Height  : " + height);
        System.out.println("Student : " + stu);

    }
}