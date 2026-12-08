public class BudgetManager {

    private double budgetLimit;
    private double totalExpense = 0;

    public BudgetManager(double budgetLimit) {
        this.budgetLimit = budgetLimit;
    }

    public void addExpense(double amount) {
        totalExpense += amount;
    }

    public boolean isExceeded() {
        return totalExpense > budgetLimit;
    }
}