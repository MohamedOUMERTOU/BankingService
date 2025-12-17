import java.time.LocalDate;

/**
 * Represents a single banking transaction
 * Immutable class to ensure data integrity
 */
public class Transaction {
    private final LocalDate date;
    private final int amount;
    private final TransactionType type;

    /**
     * Creates a new transaction
     * @param date The date of the transaction
     * @param amount The amount of money involved
     * @param type The type of transaction (DEPOSIT or WITHDRAWAL)
     */
    public Transaction(LocalDate date, int amount, TransactionType type) {
        this.date = date;
        this.amount = amount;
        this.type = type;
    }

    /**
     * Gets the transaction date
     * @return The date of the transaction
     */
    public LocalDate getDate() {
        return date;
    }

    /**
     * Gets the transaction amount
     * @return The amount of the transaction
     */
    public int getAmount() {
        return amount;
    }

    /**
     * Gets the transaction type
     * @return The type of transaction (DEPOSIT or WITHDRAWAL)
     */
    public TransactionType getType() {
        return type;
    }
}