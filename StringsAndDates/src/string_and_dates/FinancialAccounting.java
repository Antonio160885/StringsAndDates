package string_and_dates;

public class FinancialAccounting {
    private static final int MAX_TRANSACTIONS = 5;
    private Transaction[] transactions;
    private int currentIndex;
    private int transactionCount;

    public FinancialAccounting() {
        transactions = new Transaction[MAX_TRANSACTIONS];
        currentIndex = 0;
        transactionCount = 0;
    }

    public void addTransaction(Transaction transaction) {
        transactions[transactionCount] = transaction;

        currentIndex = (currentIndex + 1) % MAX_TRANSACTIONS;

        if (transactionCount < MAX_TRANSACTIONS) {
            transactionCount++;
        }
    }

    public double getTotalIncome() {
        double total = 0;
        for (int i = 0; i < transactionCount; i++) {
            Transaction t = transactions[i];
            if (t != null && t.type() == OperationType.INCOME) {
                total += t.amount();
            }
        }
        return total;
    }

    public double getTotalExpense() {
        double total = 0;
        for (int i = 0; i < transactionCount; i++) {
            Transaction t = transactions[i];
            if (t != null && t.type() == OperationType.EXPENSE) {
                total += t.amount();
            }
        }
        return total;
    }

    public double getBalance() {
        return getTotalIncome() - getTotalExpense();
    }

    public Transaction[] getLastTransactions() {
        Transaction[] result = new Transaction[transactionCount];

        for (int i = 0; i < transactionCount; i++) {
            int index = (currentIndex - 1 - i + MAX_TRANSACTIONS) % MAX_TRANSACTIONS;
            if (index < 0) index += MAX_TRANSACTIONS;

            result[i] = transactions[index];
        }
        return result;
    }
}