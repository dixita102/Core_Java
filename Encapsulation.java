class BankAccount
{
    private double balance = 200;

    public void deposit(double amount)
    {
        if(amount > 0)  //method to add money
        {
            balance += amount;
            System.out.println("The amount is deposited successfully");
        }
        else
        {
            System.out.println("Invaild amount");
        }
    }

    public void withdraw(double amount) //method to withdraw money
    {
        if(amount <= balance)
        {
            balance -= amount;
            System.out.println("Amount withdraw successfully");
        }
        else{
            System.out.println("Insufficient balance to withdraw");
        }
    }

    public double getBalance()
    {
        return balance;
    }

    
}

class Encapsulation
{
    public static void main(String args[])
    {
        BankAccount ba = new BankAccount();
        ba.deposit(1000);
        System.out.println("Your account balance is :" +ba.getBalance());
        ba.withdraw(18000);

    }
}