
package transaction;

public class Account {
    public int accNo;
    public double balance;

    public Account(int n, double b) {
        accNo = n;
        balance = b;
    }

    public void deposit(double amt) {
        balance += amt;
    }

    public void withdraw(double amt) {
        balance -= amt;
    }
}
