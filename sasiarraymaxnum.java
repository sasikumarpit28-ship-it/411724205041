import java.util.*;
public class sasiarraymaxnum {
    public static void main(String[] args){
        int [] arr =new int[] {12,9,43,8,7,6,54};
        System.out.println( "Maximum number is: " + maxnum(arr));
    }

    public static int maxnum(int[] arr){
        int max = arr[0];
        int secondmax = -1;
        for(int i=1;(i<arr.length);i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        // return max; this for finding the maximum number in the array
        for(int i=0;i<arr.length;i++){
            if(arr[i]>secondmax && arr[i]<max){
                secondmax=arr[i];
            }
        }
        return secondmax;// this for finding the second maximum number in the array
    }
} 

