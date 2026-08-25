public abstract class Account {

    // 3 fields to private
    private String accountNumber;
    private String ownerName;
    private double balance;


    // Constructor creates an account
    public Account(String accountNumber, String ownerName, double openingBalance) {

        // Check if account number is empty
        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Account number is required");
        }


        // Check if owner name is empty
        if (ownerName == null || ownerName.isBlank()) {
            throw new IllegalArgumentException("Owner name is required");
        }


        // Opening balance cannot be negative
        if (openingBalance < 0) {
            throw new IllegalArgumentException(
                    "Opening balance cannot be negative"
            );
        }


        // Store the valid values
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = openingBalance;
    }

    // Getter for account number
    public String getAccountNumber() {
        return accountNumber;
    }


    // Getter for owner name
    public String getOwnerName() {
        return ownerName;
    }


    // Getter for balance
    public double getBalance() {
        return balance;
    }


    // Deposit money into the account
    public void deposit(double amount) {


        // Amount must be greater than zero
        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Amount must be greater than 0"
            );
        }


        // Add the amount to the balance
        balance += amount;
    }


    // Withdraw money from the account
    public void withdraw(double amount)
            throws InsufficientFundsException {


        // Reject zero or negative withdrawals
        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Amount must be greater than 0"
            );
        }


        // Check if there is enough money
        if (amount > balance) {


            // Calculate how much money is missing
            double shortfall = amount - balance;


            throw new InsufficientFundsException(shortfall);
        }


        // Subtract the withdrawal
        balance -= amount;
    }


    // Each child class must provide its own account type
    public abstract String getAccountType();


    // Protected method can be used by child classes
    protected void applyWithdrawal(double amount) {


        // Subtract money from the balance
        balance -= amount;
    }


    // Displays basic account information
    @Override
    public String toString() {
        return getAccountType() + " "
                + accountNumber + " (" + ownerName + ")";
    }
}
