public class sasisumoddeven {
    public static void main(String[] args){
        int[] arr=new int[]{12,9,8,7,6,54};
        System.out.println(sumoddeven(arr));

    }
    public static int sumoddeven(int[] arr){
        int evensum =0;
        int oddsum =0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                System.out.println("The even sum is: "+evensum+=arr[i]);
            }
            else{
                System.out.println("The odd sum is: "+oddsum+=arr[i]);
                oddsum+=arr[i];
            }
        }
        return  evensum+oddsum;sum;
    }
}
