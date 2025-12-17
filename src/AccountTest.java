import java.time.LocalDate;



public class AccountTest {

    public static void main(String[] args) {
        System.out.println("=== Running Banking Service Tests ===\n");

        testAcceptanceScenario();
        testNegativeDeposit();
        testInsufficientFunds();
        testNullDate();
        testEmptyStatement();
        testMultipleTransactions();
        testZeroAmount();
        testBalanceAfterTransactions();

        System.out.println("\n=== All Tests Completed ===");
    }

    /**
     * Test 1: Acceptance Test Scenario
     * Tests the exact scenario from the requirements
     */
    private static void testAcceptanceScenario() {
        System.out.println("Test 1: Acceptance Test Scenario");
        Account account = new Account();

        account.deposit(1000, LocalDate.of(2012, 1, 10));
        account.deposit(2000, LocalDate.of(2012, 1, 13));
        account.withdraw(500, LocalDate.of(2012, 1, 14));

        account.printStatement();

        if (account.getBalance() == 2500) {
            System.out.println("✓ PASSED: Expected Balance: 2500, Actual: " + account.getBalance());
        } else {
            System.out.println("✗ FAILED: Expected Balance: 2500, Actual: " + account.getBalance());
        }
        System.out.println();
    }

    /**
     * Test 2: Exception handling - negative deposit
     */
    private static void testNegativeDeposit() {
        System.out.println("Test 2: Exception Handling - Negative Deposit");
        try {
            Account testAccount = new Account();
            testAccount.deposit(-100, LocalDate.now());
            System.out.println("✗ FAILED: Should have thrown exception");
        } catch (IllegalArgumentException e) {
            System.out.println("✓ PASSED: " + e.getMessage());
        }
        System.out.println();
    }

    /**
     * Test 3: Exception handling - insufficient funds
     */
    private static void testInsufficientFunds() {
        System.out.println("Test 3: Exception Handling - Insufficient Funds");
        try {
            Account testAccount = new Account();
            testAccount.deposit(100, LocalDate.now());
            testAccount.withdraw(200, LocalDate.now());
            System.out.println("✗ FAILED: Should have thrown exception");
        } catch (IllegalArgumentException e) {
            System.out.println("✓ PASSED: " + e.getMessage());
        }
        System.out.println();
    }

    /**
     * Test 4: Exception handling - null date
     */
    private static void testNullDate() {
        System.out.println("Test 4: Exception Handling - Null Date");
        try {
            Account testAccount = new Account();
            testAccount.deposit(100, null);
            System.out.println("✗ FAILED: Should have thrown exception");
        } catch (NullPointerException e) {
            System.out.println("✓ PASSED: " + e.getMessage());
        }
        System.out.println();
    }

    /**
     * Test 5: Empty account statement
     */
    private static void testEmptyStatement() {
        System.out.println("Test 5: Empty Account Statement");
        Account emptyAccount = new Account();
        emptyAccount.printStatement();
        System.out.println("✓ PASSED: Empty statement handled correctly");
        System.out.println();
    }

    /**
     * Test 6: Multiple transactions
     */
    private static void testMultipleTransactions() {
        System.out.println("Test 6: Multiple Transactions");
        Account multiAccount = new Account();

        multiAccount.deposit(500, LocalDate.of(2024, 1, 1));
        multiAccount.deposit(300, LocalDate.of(2024, 1, 5));
        multiAccount.withdraw(200, LocalDate.of(2024, 1, 10));
        multiAccount.deposit(1000, LocalDate.of(2024, 1, 15));
        multiAccount.withdraw(100, LocalDate.of(2024, 1, 20));

        multiAccount.printStatement();

        if (multiAccount.getBalance() == 1500) {
            System.out.println("✓ PASSED: Final Balance: " + multiAccount.getBalance());
        } else {
            System.out.println("✗ FAILED: Expected 1500, Got: " + multiAccount.getBalance());
        }
        System.out.println();
    }

    /**
     * Test 7: Zero amount validation
     */
    private static void testZeroAmount() {
        System.out.println("Test 7: Exception Handling - Zero Amount");
        try {
            Account testAccount = new Account();
            testAccount.deposit(0, LocalDate.now());
            System.out.println("✗ FAILED: Should have thrown exception for zero deposit");
        } catch (IllegalArgumentException e) {
            System.out.println("✓ PASSED: Zero deposit rejected - " + e.getMessage());
        }
        System.out.println();
    }

    /**
     * Test 8: Balance tracking accuracy
     */
    private static void testBalanceAfterTransactions() {
        System.out.println("Test 8: Balance Tracking Accuracy");
        Account account = new Account();

        account.deposit(1000, LocalDate.now());
        int balance1 = account.getBalance();

        account.deposit(500, LocalDate.now());
        int balance2 = account.getBalance();

        account.withdraw(300, LocalDate.now());
        int balance3 = account.getBalance();

        boolean passed = (balance1 == 1000) && (balance2 == 1500) && (balance3 == 1200);

        if (passed) {
            System.out.println("✓ PASSED: All balance calculations correct");
        } else {
            System.out.println("✗ FAILED: Balance tracking issue");
        }
        System.out.println("  After deposit 1000: " + balance1);
        System.out.println("  After deposit 500: " + balance2);
        System.out.println("  After withdraw 300: " + balance3);
        System.out.println();
    }
}