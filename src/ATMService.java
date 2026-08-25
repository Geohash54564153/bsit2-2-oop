public class ATMService {

    // Deposit method with 2 parameters
    public void deposit(Account account, double amount) {


        // Deposit money into the account
        account.deposit(amount);


        // Display the deposited amount
        System.out.printf(
                "Deposited PHP %.2f%n",
                amount
        );
    }


    // Same method name but 3 parameters. This is method overloading
    public void deposit(Account account,
                        double amount,
                        String note) {


        // Deposit the money
        account.deposit(amount);


        // Display the amount
        System.out.printf(
                "Deposited PHP %.2f%n",
                amount
        );


        // Display the note
        System.out.println("Note: " + note);
    }



    // double. allows multiple amounts
    public double depositAll(Account account,
                             double... amounts) {


        // Variable to store the total
        double total = 0;


        // Loop through all amounts
        for (double amount : amounts) {


            // Deposit each amount
            account.deposit(amount);


            // Add amount to total
            total += amount;
        }


        // Return the total deposited
        return total;
    }

    public void tryToReplace(Account account) {


        // Create a new account and assign it
        // to the local parameter
        account = new SavingsAccount(
                "XX-000",
                "Ghost Account",
                0,
                0
        );


        System.out.println(
                "Inside the method  : " + account
        );


        // Java passes the reference by value. This means account is only a copy of the reference from main. Reassigning this cop does not change the original account variable in main.
    }


    public void addBonus(Account account, double bonus) {


        // Modify the object using the copied reference
        account.deposit(bonus);


        // The original account is also changed because, both references point to the same object.
    }


    public void transfer(Account from,
                         Account to,
                         double amount)
            throws InsufficientFundsException {


        // Withdraw first, then this prvents money from being created, if the withdrawal fails
        from.withdraw(amount);


        // Deposit into the receiving account
        to.deposit(amount);
    }
}
