import java.util.Scanner;

public class HDFCBANK {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int balace = 0;
        do {
            System.out.println("1 : DEPOSIT -> ");
            System.out.println("2 : WITHDRAW -> ");
            System.out.println("3 : CHECK BALANCE -> ");
            System.out.println("4 : EXIT -> ");
            System.out.println("--------------------------");
            System.out.println("Enter User Choice : ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Enter the Amount :");
                    int amount = sc.nextInt();
                    balace += amount;
                    if (balace > 0) {
                        System.out.println("Balance deposit successfully....");
                    }
                    break;
                case 2:
                    System.out.println("Enter the Amount want to withdraw :");
                    amount = sc.nextInt();
                    if (amount > balace) {
                        System.out.println("insufficient balance");
                    } else {
                        balace -= amount;
                        System.out.println("withdraw successfully...");
                    }
                    break;
                case 3:
                    System.out.println("Bank Balance :");
                    System.out.println("-------------");
                    System.out.println(balace);

                    break;
                case 4:
                    System.exit(0);
                default:
                    System.out.println("wrong choice ---X");
                    break;
            }
        } while (true);
    }
}
