import java.util.Scanner;
public class sasirev {
    public static void  main(String[] args){
        Scanner sc = new Scanner (System.in);
        System.out.println("enter a number:");
        int n = sc.nextInt();
        System.out.println(revofdigit(n));


    }
    public static int revofdigit(int n){
        int rev = 0;
        while (n>0){
            int digit = n%10;
            rev= rev*10+digit;
            n=n/10;
            
        }
        return rev;
    }
}
