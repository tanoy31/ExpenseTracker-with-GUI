public class FinanceController {

    private Account account;
    private TransactionManager manager;
    private BudgetManager budget;

    public FinanceController(Account account, TransactionManager manager, BudgetManager budget) {
        this.account = account;
        this.manager = manager;
        this.budget = budget;
    }

    public double processTransaction(Transaction t) {

        account.applyTransaction(t);
        manager.addTransaction(t);

        if (t instanceof Expense) {
            budget.addExpense(t.getAmount());
        }

        return account.getBalance();
    }

    public boolean isBudgetExceeded() {
        return budget.isExceeded();
    }
}