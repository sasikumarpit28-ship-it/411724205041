import java.util.Scanner;
public class sasirollno {
    public static void main (String [] args){

        Scanner sc= new Scanner (System.in);
        int[] arr = new int []{12,43,66,76,46,56,89,23,23,30,35};
        System.out.println("Enter the RollNo to Search:");
        int trg= sc.nextInt();
        System.out.println(linearsearch(arr, trg));
    }
    public static boolean linearsearch(int []arr,int trg){

        for(int i=0;i<arr.length;i++){
            if (arr[i]==trg){
                return true;
            }
            
        
        
        }    
        return false;
        
    }
    
    
}
