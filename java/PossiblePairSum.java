import java.util.HashSet;
import java.util.Set;

public class PossiblePairSum {
    public static void main(String[] args) {
        int[] arr = { 1, 5, 7, -1, 5 };
        int sum = 6;

        Set<Integer> set = new HashSet<>();
        for(int n : arr){
            int diff = sum - n;
            System.out.println("diffff --------- "+diff);
            if (set.contains(diff)) {
                System.out.println(diff+"\t"+n);
            }
            set.add(n);
            System.out.println("set--------"+set);
        } 

    }
}
