import java.util.PriorityQueue;
public class Solution {
    public static void main(String[] args) {
        int a[] = {1,2,3,4,5};
        int k = 2;
        System.out.println(findSecond(a,k));
    }
    public static int findSecond(int a[],int k){
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int n : a){
            pq.add(n);
            System.out.println("Element added in pq : "+pq);
            if (pq.size() > k) {
                System.out.println("element poll");
                pq.poll();
            }
        }
        return pq.peek();
    }
}