
import transaction.Account;
import reports.Report;

public class Main {

    public static void main(String[] args) {

        Account a = new Account(1001, 5000);

        a.deposit(2000);

        a.withdraw(1000);

        Report r = new Report();

        r.generateReport(a);
        System.out.println("Karthik M M");
        System.out.println("1WN25CS105");
    }
}
