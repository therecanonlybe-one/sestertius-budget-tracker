/*
 * Crafted by the bare hands of therecanonlybeone :)
 *  --- Stores transactions during this run and calculates budget totals. ---
 * Disclaimer: Transaction data is temporary and is lost when the program exits.
 */
import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/** Stores transactions in memory and calculates budget totals. */
public class budget_tracker {
    private final ArrayList<transaction> transactions;
    private BigDecimal monthlySpendingLimit;

    public budget_tracker() {
        transactions = new ArrayList<>();
        monthlySpendingLimit = BigDecimal.ZERO;
    }

    /** Adds one transaction to the in-memory list. */
    public void addTransaction(transaction transaction) {
        if (transaction == null) {
            throw new IllegalArgumentException("Transaction cannot be null.");
        }
        transactions.add(transaction);
    }

    /** Returns a read-only view of the transactions recorded during this run. */
    public List<transaction> getTransactions() {
        return Collections.unmodifiableList(transactions);
    }

    /** Adds together the amounts of all income transactions. */
    public BigDecimal getTotalIncome() {
        BigDecimal total = BigDecimal.ZERO;
        for (transaction transaction : transactions) {
            if (transaction.getType() == transaction_type.INCOME) {
                total = total.add(transaction.getAmount());
            }
        }
        return total;
    }

    /** Adds together the amounts of all expense transactions. */
    public BigDecimal getTotalExpenses() {
        BigDecimal total = BigDecimal.ZERO;
        for (transaction transaction : transactions) {
            if (transaction.getType() == transaction_type.EXPENSE) {
                total = total.add(transaction.getAmount());
            }
        }
        return total;
    }

    /** Returns income minus expenses. */
    public BigDecimal getBalance() {
        return getTotalIncome().subtract(getTotalExpenses());
    }

    /** Returns expense totals grouped by category for all recorded dates. */
    public Map<category, BigDecimal> getExpensesByCategory() {
        Map<category, BigDecimal> totals = new EnumMap<>(category.class);
        for (category currentCategory : category.values()) {
            if (currentCategory != category.SALARY) {
                totals.put(currentCategory, BigDecimal.ZERO);
            }
        }

        for (transaction transaction : transactions) {
            if (transaction.getType() == transaction_type.EXPENSE) {
                category transactionCategory = transaction.getCategory();
                BigDecimal categoryTotal = totals.getOrDefault(transactionCategory, BigDecimal.ZERO);
                totals.put(transactionCategory, categoryTotal.add(transaction.getAmount()));
            }
        }
        return Collections.unmodifiableMap(totals);
    }

    /** Sets the positive monthly spending limit. */
    public void setMonthlySpendingLimit(BigDecimal limit) {
        if (limit == null || limit.signum() <= 0 || limit.stripTrailingZeros().scale() > 2) {
            throw new IllegalArgumentException("Monthly spending limit must be positive with at most two decimal places.");
        }
        monthlySpendingLimit = limit.setScale(2);
    }

    public boolean hasMonthlySpendingLimit() {
        return monthlySpendingLimit.signum() > 0;
    }

    public BigDecimal getMonthlySpendingLimit() {
        return monthlySpendingLimit;
    }

    /** Adds expenses dated in the current calendar month. */
    public BigDecimal getCurrentMonthExpenses() {
        YearMonth currentMonth = YearMonth.now();
        BigDecimal total = BigDecimal.ZERO;
        for (transaction transaction : transactions) {
            if (transaction.getType() == transaction_type.EXPENSE
                    && YearMonth.from(transaction.getDate()).equals(currentMonth)) {
                total = total.add(transaction.getAmount());
            }
        }
        return total;
    }
}