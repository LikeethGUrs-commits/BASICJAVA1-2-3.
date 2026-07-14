public class day2o1 {
    public static void main(String[] args){
        String name = "jhon Snow";
        String name1 = "jhon Snow";
        String name2 = new String("jhon Snow");

        System.out.println("the nma eis that : "+name);

        System.out.println("length:"+name.length());

        System.out.println("length:"+name.toLowerCase());

        System.out.println("length:"+name.toUpperCase());

        System.out.println("length:"+name.charAt(5));

        System.out.println("length:"+name.substring(3));

        System.out.println("length:"+name.substring(1,4));

        System.out.println("length:"+name.equals("jhon Snow"));

        System.out.println(name==name2);
        System.out.println(name.equals(name1));

        System.out.println("length:"+name.equalsIgnoreCase("jhon now"));

        System.out.println("length:"+name.compareTo("hon Snow"));

        System.out.println("length:"+name.contains("Snow"));



    }
}
