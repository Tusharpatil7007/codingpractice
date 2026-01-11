public class Pattern2 {
    public static void main(String[] args) {
        int n =13; 
        for(int i=1;i<=7;i++){
            for(int j=1;j<=n;j++){
                if (j<=8-i) 
                    System.out.print((char)(64+j)+" ");
                else if(j>=6+i)
                    System.out.print((char)(78-j)+" ");
                else
                    System.out.print("  ");
            }
            System.out.println();
        }
    }

   
}
