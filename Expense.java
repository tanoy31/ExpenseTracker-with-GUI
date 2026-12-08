public class Expense extends Transaction {

    public Expense(double amount, String category) {
        super(amount, category);
    }

    public double calculateImpact() {
        return -amount;
    }
}