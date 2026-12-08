public class Income extends Transaction {

    public Income(double amount, String category) {
        super(amount, category);
    }

    public double calculateImpact() {
        return amount;
    }
}