import java.util.Scanner;

public class DuckNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        String n = sc.next();

        // Check first digit
        if (n.charAt(0) == '0') {
            System.out.println("Number is NOT Duck (leading zero)");
            return;
        }

        boolean flag = false;

        // Check remaining digits
        for (int i = 1; i < n.length(); i++) {
            if (n.charAt(i) == '0') {
                flag = true;
                break;
            }
        }

        if (flag)
            System.out.println("Number is Duck");
        else
            System.out.println("Number is NOT Duck");
    }
}
