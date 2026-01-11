public class PracticeCode {
    public static void main(String x[]){
        int n = 500;
        for(int i=1;i<=n;i++){
            if (isPerfect(i)) {
                System.out.print(i+"\t");
            }
        }
    }
    
    public static boolean isPerfect(int n){
        int sum = 0;
        int temp = n;
        for(int i=1;i<temp;i++){
            if (temp % i == 0) {
                sum += i;
            }
        }
        return sum == n;
    }
}