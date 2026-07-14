public class newone {
    public static void main(String[] args) {

        // Byte Range
        System.out.println("Byte Range");
        System.out.println("----------------------------");
        byte byteValue = 127;
        System.out.println("Example byte value: " + byteValue);
        System.out.println("Minimum byte value: " + Byte.MIN_VALUE);
        System.out.println("Maximum byte value: " + Byte.MAX_VALUE);

        System.out.println();

        // Float Range
        System.out.println("Float Range");
        System.out.println("----------------------------");
        float floatValue = 1.7f;
        System.out.println("Example float value: " + floatValue);
        System.out.println("Minimum float value: " + Float.MIN_VALUE);
        System.out.println("Maximum float value: " + Float.MAX_VALUE);

        System.out.println("char Range");
        System.out.println("----------------------------");
        char Value = 1;
        System.out.println("Example char value: " + Value);
        System.out.println("Minimum char value: " +(int)Character.MIN_VALUE);
        System.out.println("Maximum char value: " +(int)Character.MAX_VALUE);

        System.out.println((char)0x2665);
        System.out.println(new String(Character.toChars(0x1F609)));
    }
}