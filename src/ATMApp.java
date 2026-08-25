import java.util.Scanner;

public class ATMApp {


    public static void main(String[] args) {


        // Scanner reads user input
        Scanner input = new Scanner(System.in);

        // Create ATMService object
        ATMService atm = new ATMService();

        // Create the test savings account
        Account account = new SavingsAccount(
                "SA-1001",
                "Juan Dela Cruz",
                5000.0,
                0.02
        );


        // Controls the menu loop
        boolean running = true;


        // Keep showing the menu until the user chooses 0
        while (running) {


            // Display account information
            printHeader(account);


            // Display menu options
            printMenu();


            System.out.print("Choose an option: ");


            try {


                // Read menu choice
                int choice = Integer.parseInt(
                        input.nextLine()
                );


                // Select an action
                switch (choice) {

                    // OPTION 1: CHECK BALANCE
                    case 1:


                        System.out.printf(
                                "Balance: PHP %.2f%n",
                                account.getBalance()
                        );


                        break;

                    // OPTION 2: DEPOSIT
                    case 2:


                        System.out.print(
                                "Enter amount to deposit: "
                        );


                        // Convert input to double
                        double deposit =
                                Double.parseDouble(
                                        input.nextLine()
                                );


                        // Call the overloaded deposit method
                        atm.deposit(account, deposit);


                        // Display new balance
                        System.out.printf(
                                "New balance: PHP %.2f%n",
                                account.getBalance()
                        );


                        break;

                    // OPTION 3: WITHDRAW
                    case 3:


                        System.out.print(
                                "Enter amount to withdraw: "
                        );


                        // Read withdrawal amount
                        double withdraw =
                                Double.parseDouble(
                                        input.nextLine()
                                );


                        // Withdraw money
                        account.withdraw(withdraw);


                        // Display result
                        System.out.printf(
                                "Withdrew PHP %.2f. "
                                        + "New balance: PHP %.2f%n",
                                withdraw,
                                account.getBalance()
                        );


                        break;

                    // OPTION 4: MULTIPLE DEPOSITS
                    case 4:


                        // Varargs allows multiple amounts
                        double total = atm.depositAll(
                                account,
                                100,
                                250.5,
                                300
                        );


                        // Display total deposited
                        System.out.printf(
                                "Total deposited: PHP %.2f%n",
                                total
                        );


                        // Display new balance
                        System.out.printf(
                                "New balance: PHP %.2f%n",
                                account.getBalance()
                        );


                        break;


                    // OPTION 5: PASS-BY-VALUE

                    case 5:


                        // Show balance before changes
                        System.out.printf(
                                "Balance before: PHP %.2f%n",
                                account.getBalance()
                        );


                        // Try to replace the account
                        atm.tryToReplace(account);


                        // The original account is still used
                        System.out.println(
                                "After tryToReplace: " + account
                        );


                        // Add bonus to original account
                        atm.addBonus(account, 50);


                        // Show new balance
                        System.out.printf(
                                "Balance after addBonus: PHP %.2f%n",
                                account.getBalance()
                        );


                        break;

                    // OPTION 0: EXIT
                    case 0:


                        // Stop the loop
                        running = false;


                        System.out.println(
                                "Thank you for using Liceo ATM!"
                        );


                        break;


                    // Invalid menu choice
                    default:


                        System.out.println(
                                "Invalid option. Choose 0 to 5."
                        );
                }


                // Handles insufficient money
            } catch (InsufficientFundsException e) {


                System.out.println(
                        "Error: " + e.getMessage()
                );


                System.out.printf(
                        "You need PHP %.2f more.%n",
                        e.getShortfall()
                );


                // Handles letters or invalid number input
            } catch (NumberFormatException e) {


                System.out.println(
                        "Error: Please type a number, not letters."
                );


                // Handles invalid amounts
            } catch (IllegalArgumentException e) {


                System.out.println(
                        "Error: " + e.getMessage()
                );


                // Always runs after every menu action
            } finally {


                System.out.println(
                        "---------------------------------"
                );
            }
        }


        // Close Scanner
        input.close();
    }

    public static void printHeader(Account account) {


        System.out.println(
                "================================="
        );


        System.out.println(
                "     LICEO ATM MACHINE"
        );


        System.out.println(
                "================================="
        );


        // Display account number and owner
        System.out.println(
                "Account : "
                        + account.getAccountNumber()
                        + " (" + account.getOwnerName() + ")"
        );


        // Display account type
        System.out.println(
                "Type    : " + account.getAccountType()
        );


        // Display current balance
        System.out.printf(
                "Balance : PHP %.2f%n",
                account.getBalance()
        );


        System.out.println(
                "---------------------------------"
        );
    }

    public static void printMenu() {


        System.out.println("[1] Check Balance");
        System.out.println("[2] Deposit");
        System.out.println("[3] Withdraw");
        System.out.println("[4] Deposit Multiple Amounts");
        System.out.println("[5] Pass-by-Value Demo");
        System.out.println("[0] Exit");
    }
}