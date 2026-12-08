public class Account {

    private String name;
    private double balance;

    public Account(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    public void applyTransaction(Transaction t) {
        balance += t.calculateImpact();
    }

    public double getBalance() {
        return balance;
    }

    public String getName() {
        return name;
    }
}