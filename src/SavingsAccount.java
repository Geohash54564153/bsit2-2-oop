// SavingsAccount inherits from Account
public class SavingsAccount extends Account {


    // Minimum balance required for savings
    public static final double MAINTAINING_BALANCE = 500.0;


    // Interest rate of the savings account
    private double interestRate;


    // Constructor for SavingsAccount
    public SavingsAccount(String accountNumber,
                          String ownerName,
                          double openingBalance,
                          double interestRate) {


        // Call the parent constructor first
        super(accountNumber, ownerName, openingBalance);


        // Store the interest rate
        this.interestRate = interestRate;
    }


    // Override the abstract method from Account
    @Override
    public String getAccountType() {
        return "SAVINGS";
    }


    // Savings account has its own withdrawal rule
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


        // Savings balance cannot go below PHP 500
        if (remaining < MAINTAINING_BALANCE) {


            // Calculate how much is needed to maintain PHP 500
            double shortfall =
                    MAINTAINING_BALANCE - remaining;


            throw new InsufficientFundsException(shortfall);
        }


        // Use the parent withdrawal method
        super.withdraw(amount);
    }


    // Calculates monthly interest
    public double monthlyInterest() {
        return getBalance() * interestRate / 12;
    }
}
