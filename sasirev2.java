import java.util.Scanner;
public class sasirev2 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = sc.nextInt();
        System.out.println(sumOfDigit(n));
    }

    public static int sumOfDigit(int n) {
        int rev = 0;
        while (n > 0) {
            int i = n % 10;
            rev= rev * 10 + i  ;
            n = n / 10;
        }
            if(rev!=n){
                System.out.println("Palindrome");
            }
            else{
                System.out.println("Not a Palindrome");
            }
        
        return rev;
    }
     
}