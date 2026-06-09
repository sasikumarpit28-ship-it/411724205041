import java.util.*;
public class main{
    int n=5;
    for(int i=1;i<=n;i++){
        for(int j=1;j<=i;j++){
            System.out.println("*");
            if(j !=1){
                System.out.println(" ");
            }
        }
        System.out.println();
    }
}