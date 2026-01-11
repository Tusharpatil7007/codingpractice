import java.util.Arrays;

public class RemoveDuplicate {
    public static void main(String x[]){
        int a[] = {10, 20, 20, 30, 40, 40, 50};
        int index = 0;
        for(int i=1;i<a.length;i++){
            if (a[index] != a[i]) {
                index++;
                a[index] = a[i];
            }
        }
        for(int i=0;i<=index;i++){
            System.out.println(a[i]);
        }
    }
    //  public static int removeDuplicates(int[] nums) {
    //     if (nums.length == 0) return 0;

    //     int index = 0; // last unique position

    //     for (int i = 1; i < nums.length; i++) {
    //         if (nums[index] != nums[i]) {
    //             index++;
    //             nums[index] = nums[i];
    //         }
    //     }
    //     return index + 1; // number of unique elements
    // }
}
