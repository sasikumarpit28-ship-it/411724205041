public class sasifactors {
    public static void main(String[] args) {
        factors(100);
    } 
    public static void factors(int n){
        System.out.println("Factors of " + n + " are:");
        for (int i = 2; i <= n/2; i++){
            
            if (n % i == 0){
                System.out.println(i);
                System.out.println(n/i);
            
            }
        }
    }
    
    
}

