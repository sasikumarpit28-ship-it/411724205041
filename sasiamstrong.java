import java.util.Scanner;
public class sasiamstrong{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = sc.nextInt();
        System.out.println(amstrong(n));
    }
    public static int amstrong(int n){
        int temp = n;
        int sum = 0;
        while (temp > 0){
            int i = temp % 10;
            sum = sum + i * i * i;
            temp = temp / 10;
        }
        if (sum == n){
            System.out.println("Armstrong number");
        }
        else{
            System.out.println("Not an Armstrong number");
        }
        return sum;
    }
}