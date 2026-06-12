import java.util.Scanner;
public class sasiifelse{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Mark:");
        int n=  sc.nextInt();
        if( n<=100 && n>=90){
            System.err.println("A Grade");

        }
        else if (n<=89 && n>=75){
            System.out.println("B Grade");
        }
        else if (n<=74 && n>=60){
            System.out.println("C Grade");
        }
        else if(n<=59 && n>=50){
            System.out.println("D Grade");
        }
        else if (n<=50 && n>40){
            System.err.println("E Grade");
        }
        else{
            System.out.println("FAIL ");
        }
    }
}