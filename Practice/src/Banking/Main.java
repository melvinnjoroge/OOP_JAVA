package Banking;


public class Main {
    public static void main(String[] args) {
        // 1. Creating objects using constructors
        System.out.println("=== Creating Accounts ===");
        BankAccount account1 = new BankAccount("ACC1001", "Dexter Morgan", "Savings", 5000.00);
        BankAccount account2 = new BankAccount(); // Using default constructor

        // 2. Modifying appropriate attributes using setters
        account2.setAccountNumber("ACC1002");
        account2.setAccountHolder("Brian Ochieng");
        account2.setAccountType("Current");

        // Display initial details
        account1.displayAccountDetails();
        account2.displayAccountDetails();

        // 3. Accessing information using getters
        System.out.println("Checking Account 1 Holder via Getter: " + account1.getAccountHolder());
        System.out.println("Checking Account 1 Balance via Getter: KES " + account1.getBalance());

        // 4. Valid transactions (Depositing & Withdrawing)
        System.out.println("\n=== Valid Transactions (Account 1) ===");
        account1.deposit(2500.00);
        account1.withdraw(1500.00);

        // 5. Handling invalid transactions & validation rules
        System.out.println("\n=== Testing Invalid Operations ===");
        account1.deposit(-500.00);        // Negative deposit
        account1.withdraw(-100.00);       // Negative withdrawal
        account1.withdraw(50000.00);      // Overdraft attempt
        account2.setAccountHolder("");    // Empty account holder

        // Final account states
        System.out.println("\n=== Final Account Details ===");
        account1.displayAccountDetails();
        account2.displayAccountDetails();
    }
}


