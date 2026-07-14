import java.util.Locale;

public class day2test1 {
    public static void main(String[] args){
        String name ="Thor";
        System.out.println("the name is that : "+name);
        System.out.println("the length of the name is that : "+name.length());

        System.out.println("the first and last char of the sting is : "+name.charAt(0)+" : /// : "+name.charAt(name.length()-1));

        String name2 ="Java Programming";
        System.out.println("the uppercase of this string : "+name2.toUpperCase());
        System.out.println("the lowercase of this string : "+name2.toLowerCase());

        String name1 = "java";
        String name3 = "JAVA";
        System.out.println("The equals of this string is : "+name1.equals(name3));
        System.out.println("The equalsIgnore  of this string is : "+name1.equalsIgnoreCase(name3));
    }
}
