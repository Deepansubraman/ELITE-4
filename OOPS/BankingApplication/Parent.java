package OOPS.BankingApplication;

public class Parent {
    protected User user;

    public Parent(User user) {
        this.user = user;
    }

    public double getBalance() {
        return user.getbalance();
    }
}
