public class tet10 {
    public static void main(String[] args) {
        int math = 25;
        int english = 24;
        int science = 25;
        int ADA =25;
        int BAD =24;
        int total = math+english+science+ADA+BAD;
        int average = (math+english+science+ADA+BAD)/5;
        double percntage = ((double)(math+english+science+ADA+BAD)/125)* 100;
        System.out.println("the total : "+total);
        System.out.println("the avergarge : "+average);
        System.out.println("the percentage : "+percntage+"%");
    }
}
