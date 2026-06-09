public class sasiprime {
    public static void main(String [] args){
        int n=4;
        System.out.println(prime(n));
    }
    public static boolean prime(int n){
        if(n<=1){
            return false;
        }
        for(int i=2;i<=n/i;i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
}
