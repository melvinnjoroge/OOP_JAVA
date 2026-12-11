package Banking;

public class BankAccount {
    // Private attributes for encapsulation
    private String accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance;

    // 1. Default constructor
    public BankAccount() {
        this.accountNumber = "0000000000";
        this.accountHolder = "Unknown";
        this.accountType = "Savings";
        this.balance = 0.0;
    }

    // 2. Parameterised constructor
    public BankAccount(String accountNumber, String accountHolder, String accountType, double initialBalance) {
        setAccountNumber(accountNumber);
        setAccountHolder(accountHolder);
        setAccountType(accountType);
        
        if (initialBalance < 0) {
            System.out.println("Error: Initial balance cannot be negative. Setting balance to 0.0.");
            this.balance = 0.0;
        } else {
            this.balance = initialBalance;
        }
    }

    // 3. Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    // 4. Appropriate setters (No setBalance() to protect integrity)
    public void setAccountNumber(String accountNumber) {
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            System.out.println("Error: Account number cannot be empty.");
        } else {
            this.accountNumber = accountNumber;
        }
    }

    public void setAccountHolder(String accountHolder) {
        if (accountHolder == null || accountHolder.trim().isEmpty()) {
            System.out.println("Error: Account holder name cannot be empty.");
        } else {
            this.accountHolder = accountHolder;
        }
    }

    public void setAccountType(String accountType) {
        if (accountType != null && (accountType.equalsIgnoreCase("Savings") || accountType.equalsIgnoreCase("Current"))) {
            this.accountType = accountType;
        } else {
            System.out.println("Error: Invalid account type. Defaulting to Savings.");
            this.accountType = "Savings";
        }
    }

    // 5. Deposit method
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Transaction Failed: Deposit amount must be positive.");
        } else {
            balance += amount;
            System.out.printf("Deposited KES %.2f. New Balance: KES %.2f%n", amount, balance);
        }
    }

    // 6. Withdraw method
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Transaction Failed: Withdrawal amount must be positive.");
        } else if (amount > balance) {
            System.out.printf("Transaction Failed: Insufficient funds. Available balance is KES %.2f%n", balance);
        } else {
            balance -= amount;
            System.out.printf("Withdrew KES %.2f. New Balance: KES %.2f%n", amount, balance);
        }
    }

    // 7. Display Account Details
    public void displayAccountDetails() {
        System.out.println("---------------------------------");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Account Type   : " + accountType);
        System.out.printf("Balance        : KES %.2f%n", balance);
        System.out.println("---------------------------------");
    }
}


