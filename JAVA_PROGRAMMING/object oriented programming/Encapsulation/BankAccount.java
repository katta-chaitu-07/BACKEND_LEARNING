class Account
{
    private double Balance = 10000;

    public double getBalance()
    {
        return Balance;
    }

    public void setBalance(double Balance)
    {
        if(Balance > 0)
        {
            this.Balance = Balance;
        }
    }
}

public class BankAccount
{
    public static void main(String args[])
    {
        Account  acc = new Account();

        System.out.println("Balance : " + acc.getBalance());

        acc.setBalance(150000);

        System.out.println("Balance : " + acc.getBalance());
    }
}