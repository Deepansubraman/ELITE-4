package OOPS.BankingApplication;

public class Withdraw {
    private User user;

    public Withdraw(User user) {
        this.user = user;
    }

    public void withdrawAmount(double amount) throws InsufficientBalanceException {
        double currentBalance = user.getbalance();

        if (amount > 0 && amount <= currentBalance) {
            user.setbalance(currentBalance - amount);
            System.out.println("Withdrawn: $" + amount);
        } else {
            throw new InsufficientBalanceException("Error: Withdrawal amount exceeds available balance.");
        }
    }
}
