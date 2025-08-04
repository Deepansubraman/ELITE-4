package OOPS.BankingApplication;

import java.util.*;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String userName = sc.nextLine();

        double balance = 1000.0;

        while (true) {
            System.out.println("\nWelcome " + userName + "!");
            System.out.println("1. Withdraw");
            System.out.println("2. Deposit");
            System.out.println("3. Check Bank Balance");
            System.out.println("4. Exit");
            System.out.print("Enter Your Choice: ");
            int n = sc.nextInt();

            switch (n) {
                case 1:
                    System.out.print("Enter The Amount To Withdraw: ");
                    double withdrawAmount = sc.nextDouble();
                    Withdraw w = new Withdraw(balance);
                    try {
                        balance = w.withdrawAmount(withdrawAmount);
                    } catch (InsufficientBalanceException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 2:
                    System.out.print("Enter The Amount To Deposit: ");
                    double depositAmount = sc.nextDouble();
                    Deposit d = new Deposit(balance);
                    balance = d.depositAmount(depositAmount);
                    break;

                case 3:
                    System.out.println(userName + ", Your Bank Balance: $" + balance);
                    break;

                case 4:
                    System.out.println("Thank you for banking with us.");
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
