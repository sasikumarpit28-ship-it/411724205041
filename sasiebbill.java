import java.util.Scanner;

public class sasiebbill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter EB units: ");
        int eb = sc.nextInt();

        int tb;

        if (eb >0 && eb<= 100) {
            tb = eb * 5;
        } else if (eb>100 && eb <= 200) {
            tb = (100 * 5) + ((eb - 100) * 6);
        } else if (eb>200 && eb <= 300) {
            tb = (100 * 5) + (100 * 6) + ((eb - 200) * 7);
        } else if (eb >300 && eb<= 700) {
            tb = (100 * 5) + (100 * 6) + (100 * 7) + ((eb - 300) * 8);
        } else {
            System.out.println("Out of range.");
            sc.close();
            return;
        }

        System.out.println("Total Bill = " + tb);

        sc.close();
    }
}