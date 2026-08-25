// CheckingAccount inherits from Account
public class CheckingAccount extends Account {


    // Maximum amount the account can go below zero
    private double overdraftLimit;


    // Constructor for CheckingAccount
    public CheckingAccount(String accountNumber,
                           String ownerName,
                           double openingBalance,
                           double overdraftLimit) {


        // Call parent constructor first
        super(accountNumber, ownerName, openingBalance);


        // Store the overdraft limit
        this.overdraftLimit = overdraftLimit;
    }


    // Return the account type
    @Override
    public String getAccountType() {
        return "CHECKING";
    }


    // Checking account has a different withdrawal rule
    @Override
    public void withdraw(double amount)
            throws InsufficientFundsException {


        // Amount must be positive
        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Amount must be greater than 0"
            );
        }


        // Calculate the balance after withdrawal
        double remaining = getBalance() - amount;


        // Check if withdrawal exceeds overdraft limit
        if (remaining < -overdraftLimit) {


            // Calculate the amount over the allowed limit
            double shortfall =
                    (-overdraftLimit) - remaining;


            throw new InsufficientFundsException(shortfall);
        }

        // Apply the withdrawal. We do not use super.withdraw, because the parent. THis method does not allow the balance to become negative
        applyWithdrawal(amount);
    }
}
