import java.util.ArrayList;
import java.util.Collections;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Main Account class that handles banking operations
 * Supports deposits, withdrawals, and statement printing
 */
public class Account {
    private int balance;
    private final ArrayList<Transaction> transactions;
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    /**
     * Creates a new account with zero balance
     */
    public Account() {
        this.balance = 0;
        this.transactions = new ArrayList<>();
    }

    /**
     * Deposits money into the account
     * @param amount The amount to deposit (must be positive)
     * @param date The date of the deposit (cannot be null)
     * @throws IllegalArgumentException if amount is negative or zero
     * @throws NullPointerException if date is null
     */
    public void deposit(int amount, LocalDate date) {
        if (date == null) {
            throw new NullPointerException("Date cannot be null");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }

        transactions.add(new Transaction(date, amount, TransactionType.DEPOSIT));
        balance += amount;
    }

    /**
     * Withdraws money from the account
     * @param amount The amount to withdraw (must be positive and not exceed balance)
     * @param date The date of the withdrawal (cannot be null)
     * @throws IllegalArgumentException if amount is negative, zero, or exceeds balance
     * @throws NullPointerException if date is null
     */
    public void withdraw(int amount, LocalDate date) {
        if (date == null) {
            throw new NullPointerException("Date cannot be null");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient funds. Current balance: " + balance);
        }

        transactions.add(new Transaction(date, amount, TransactionType.WITHDRAWAL));
        balance -= amount;
    }

    /**
     * Prints the bank statement showing all transactions
     * Displays transactions in reverse chronological order (newest first)
     * Format: DATE | AMOUNT | BALANCE
     */
    public void printStatement() {
        System.out.println("DATE       | AMOUNT  | BALANCE");

        if (transactions.isEmpty()) {
            return;
        }

        // Create a copy to avoid modifying original list
        ArrayList<Transaction> sortedTransactions = new ArrayList<>(transactions);

        // Sort by date descending (newest first)
        Collections.sort(sortedTransactions, (t1, t2) -> t2.getDate().compareTo(t1.getDate()));

        int runningBalance = balance;

        // Calculate balances in reverse
        ArrayList<Integer> balances = new ArrayList<>();
        for (Transaction t : sortedTransactions) {
            balances.add(runningBalance);
            if (t.getType() == TransactionType.DEPOSIT) {
                runningBalance -= t.getAmount();
            } else {
                runningBalance += t.getAmount();
            }
        }

        // Print transactions with correct balances
        for (int i = 0; i < sortedTransactions.size(); i++) {
            Transaction t = sortedTransactions.get(i);
            String dateStr = t.getDate().format(DATE_FORMATTER);
            String amountStr = (t.getType() == TransactionType.DEPOSIT ? "+" : "-") + t.getAmount();
            System.out.println(dateStr + " | " + amountStr + " | " + balances.get(i));
        }
    }

    /**
     * Gets the current account balance
     * @return The current balance
     */
    public int getBalance() {
        return balance;
    }
}