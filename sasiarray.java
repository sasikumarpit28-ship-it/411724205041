import java.util.*;
import java.util.Scanner;
public class sasiarray{
    public static void main (String [] args){
        // int [] arr = new int[10];
        // double [] arr = new double[10];
        // arr = new int[5];
        // int[] arr = new int[] {1,2,3,4,5,6,7,8};
        // int arr[] = new int [5];
        // int[] arr = new int[] {1,2,3,4,5,6,7,8,9};
        // System.out.println(arr[0]);
        // arr[1]=200;
        // arr[2]++;
        // Scanner sc = new Scanner (System.in);
        // System.out.println("Enter the size of the arrays:");
        // int n = sc.nextInt();
        // int arr[]= new int[n];
        // for(int i=0;i<n;i++){
        //     System.out.print("Element at index  "+i);
        //     arr[i]=sc.nextInt();

        //
        System.out.println(calculateSum(new int[] {1,2,3,4,5,6,7,8,9}));
        }

        // System.out.println(arr.length); GIVES THE SIZE OF THE ARRAY
        public static int calculateSum(int[] arr) {
            int target = 7;
            for (int i = 0; i < arr.length; i++) {
                target = arr[i];
            }
            return target;
        }        

}