import java.util.Scanner;

public class tes3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number (1-26): ");
        char letter = sc.next().charAt(0);

        switch (letter) {
            case 'a' :
                System.out.println("its the vowel a");
                break;

            case 'e':
                System.out.println("the vowel is that e");
                break;

            case 'i':
                System.out.println("the vowel is that  i");
                break;

            case 'o':
                System.out.println("the vowel is that  o");
                break;

            case 'u':
                System.out.println("the vowel is that  u");
                break;


            default:
                System.out.println("the letter is consonent");
        }

        sc.close();
    }
}