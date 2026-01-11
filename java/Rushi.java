import java.util.*;
public class Rushi {
    public static void main(String[] args) {
        int a[]= { 1, 1, 2 };
        //int result[] = new int[a.length];
        // LinkedHashSet<String> set = new LinkedHashSet<>();
        int count = 1;
        for (int i = 1; i < a.length; i++) {
            if(a[i] != a[i-1])
            a[count++] = a[i];
        }
        
        // for(int i = 0;i<count;i++){
        //     System.out.println(a[i]);
        // }
        for(int i=0;i<count;i++){
            for(int j=0;j<count;j++){
                System.out.println(a[i]+" "+a[j]);
            }
        }

    }
}
