package OOPS.BankingApplication;

public class User {
    private String userName;
    private double balance;
    public User(double balance,String userName)
    {
        this.balance=balance;
        this.userName=userName;
    }
   public double getbalance()
   {
    return balance;
   }
   public String getuserName()
   {
    return userName;
   }

}

