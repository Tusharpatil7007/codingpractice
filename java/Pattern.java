import java.util.*;
public class Pattern {
    public static void main(String x[]){
        int n = 10;
        for(int i=1;i<=n;i++){
            for(int j = i;j<=n;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
        for(int i=n-1;i>=1;i--){
            for(int j =i;j<=n;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
}