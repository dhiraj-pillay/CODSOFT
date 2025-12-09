
package AtmInterface;


public class Useraccountdata {
    


    private double balance;

    public Useraccountdata(double initialAmount) {
        this.balance = initialAmount;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public boolean withdraw(double amount) {
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }
}


