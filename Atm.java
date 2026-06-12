import java.util.*;
public class Atm {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int n;
        int n500=a/500;
        a %=500;
        int n200=a/200;
        a %=200;
        int n100=a/100;
        a%=100;
        System.out.println("the count of 500 =:"+n500);
        System.out.println("the count of 200 =:"+n200);
        System.out.println("the count of 100 =:"+n100);
        
    }
}
