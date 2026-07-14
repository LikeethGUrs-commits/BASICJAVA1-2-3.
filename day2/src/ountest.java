import java.util.HashMap;
import java.util.Scanner;

public class ountest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        HashMap<String, String> users = new HashMap<>();
        users.put("4AI23CD099", "ROy123");
        users.put("4AI23CD100", "abc123");

        System.out.print("Username: ");
        String un = sc.next();

        System.out.print("Password: ");
        String ps = sc.next();

        if (users.containsKey(un) && users.get(un).equals(ps)) {
            System.out.println("Login Successful");
        } else {
            System.out.println("Login Failed");
        }

        sc.close();
    }
}