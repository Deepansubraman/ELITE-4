package OOPS.BankingApplication;

public class Deposit  extends User{
    public Deposit(double balance)
    {
        super(balance);
    }
    public double depositAmount(double amount)
    {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
        return balance;
    }
}
