import java.util.*;
public class Duplicate {
    public static void main(String[] args) {
        int a[] = {1,2,3,1,2};
        for(int i=0;i<a.length;i++){
            for(int j=i+1;j<a.length;j++){
                if (a[i] == a[j]) {
                    boolean alreadyFound = false;
                    for(int k=0;k<i;k++){
                        if (a[i] == a[k]) {
                            alreadyFound = true;
                            break;
                        }
                    }
                    if (!alreadyFound) {
                        System.out.println(a[i]);
                    }
                    break;
                }
            }
        }
    }
}
