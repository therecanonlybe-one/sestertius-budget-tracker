/*
 * Crafted by the bare hands of therecanonlybeone :)
 *  --- Represents one validated income or expense transaction. ---
 * Disclaimer: Transaction data is temporary and is lost when the program exits.
 */
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

/** Stores the amount, type, category, date, and description for one transaction. */
public class transaction {
    private final BigDecimal amount;
    private final transaction_type type;
    private final category transactionCategory;
    private final LocalDate date;
    private final String description;

    /** Creates a transaction and checks that its required values are valid. */
    public transaction(BigDecimal amount, transaction_type type, category transactionCategory,
            LocalDate date, String description) {
        Objects.requireNonNull(amount, "Amount cannot be null.");
        if (amount.signum() <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
        if (amount.stripTrailingZeros().scale() > 2) {
            throw new IllegalArgumentException("Amount cannot have more than two decimal places.");
        }

        this.amount = amount.setScale(2);
        this.type = Objects.requireNonNull(type, "Transaction type cannot be null.");
        this.transactionCategory = Objects.requireNonNull(transactionCategory, "Category cannot be null.");
        if (this.type == transaction_type.INCOME
                && this.transactionCategory != category.SALARY
                && this.transactionCategory != category.OTHER) {
            throw new IllegalArgumentException("Income transactions must use SALARY or OTHER.");
        }
        if (this.type == transaction_type.EXPENSE
                && this.transactionCategory != category.FOOD
                && this.transactionCategory != category.TRANSPORT
                && this.transactionCategory != category.BILLS
                && this.transactionCategory != category.ENTERTAINMENT
                && this.transactionCategory != category.OTHER) {
            throw new IllegalArgumentException("Expense transactions must use an expense category.");
        }
        this.date = Objects.requireNonNull(date, "Date cannot be null.");
        this.description = Objects.requireNonNull(description, "Description cannot be null.").trim();
        if (this.description.isEmpty()) {
            throw new IllegalArgumentException("Description cannot be empty.");
        }
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public transaction_type getType() {
        return type;
    }

    public category getCategory() {
        return transactionCategory;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getDescription() {
        return description;
    }
}