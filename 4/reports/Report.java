
package reports;

import transaction.Account;

public class Report {
    public void display(Account a) {
        System.out.println("Account No: " + a.accNo);
        System.out.println("Balance: " + a.balance);
    }
}
