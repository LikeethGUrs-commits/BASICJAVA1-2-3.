public class day2 {
    public static void main(String[] args) {
        String s1 ="hello";
        System.out.println("the things is : "+s1);

        s1.concat("hellle");
        System.out.println("the this is to be is  : "+s1);

        String s2=s1.concat("world");
        System.out.println("the new thigs is the : "+s2);
        System.out.println("the 2nd new thing is that :"+s1);
        s1=s1.concat("newone");
        System.out.println("the new thing is that : "+s1);
    }
}
