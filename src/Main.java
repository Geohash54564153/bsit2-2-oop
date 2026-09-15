import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);
    static PaymentGateway gateway = new PaymentGateway();

    public static void main(String[] args) {

        // Sample payments for testing
        gateway.add(new GCashPayment(
                1001,
                "Ana",
                1500.00,
                "0917-555-0134"
        ));

        gateway.add(new MayaPayment(
                1002,
                "Jerome",
                899.50,
                "jerome@liceo.edu.ph"
        ));

        gateway.add(new CashPayment(
                1003,
                "Liza",
                250.00
        ));

        while (true) {

            System.out.println();
            System.out.println("================================");
            System.out.println("          LICEO PAY");
            System.out.println("================================");
            System.out.println("1. Make Payment");
            System.out.println("2. Show All Receipts");
            System.out.println("3. Find Payment");
            System.out.println("4. Total Collected");
            System.out.println("5. Refund All");
            System.out.println("6. Show Service Fees");
            System.out.println("0. Exit");
            System.out.println("================================");

            System.out.print("Choose an option: ");

            String input = scanner.nextLine();

            int choice;

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {

                case 1:
                    makePayment();
                    break;

                case 2:
                    gateway.processAll();
                    break;

                case 3:
                    findPayment();
                    break;

                case 4:
                    System.out.printf(
                            "Total collected: PHP %.2f%n",
                            gateway.totalCollected()
                    );
                    break;

                case 5:
                    System.out.println(
                            "Refunding every payment that can be refunded:"
                    );
                    gateway.refundAll();
                    break;

                case 6:
                    System.out.println(
                            "Service fees (the two serviceFee methods):"
                    );
                    gateway.showServiceFees();
                    break;

                case 0:
                    System.out.println("Thank you for using LICEO PAY.");
                    scanner.close();
                    return;

                default:
                    System.out.println(
                            "Invalid option. Please choose 0-6."
                    );
            }
        }
    }

    public static void makePayment() {

        try {
            System.out.print("Enter payment ID: ");
            int id = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter payer name: ");
            String name = scanner.nextLine();

            System.out.print("Enter amount: ");
            double amount = Double.parseDouble(scanner.nextLine());

            System.out.println();
            System.out.println("Choose payment method:");
            System.out.println("1. GCash");
            System.out.println("2. Maya");
            System.out.println("3. Cash");

            System.out.print("Choice: ");
            int method = Integer.parseInt(scanner.nextLine());

            Payment payment;

            switch (method) {

                case 1:
                    System.out.print("Enter mobile number: ");
                    String mobile = scanner.nextLine();

                    payment = new GCashPayment(
                            id,
                            name,
                            amount,
                            mobile
                    );

                    break;

                case 2:
                    System.out.print("Enter email: ");
                    String email = scanner.nextLine();

                    payment = new MayaPayment(
                            id,
                            name,
                            amount,
                            email
                    );

                    break;

                case 3:
                    payment = new CashPayment(
                            id,
                            name,
                            amount
                    );

                    break;

                default:
                    System.out.println("Invalid payment method.");
                    return;
            }

            gateway.add(payment);

            System.out.println();
            System.out.println("Payment added successfully.");
            payment.printReceipt();
            payment.printThankYou();

        } catch (NumberFormatException e) {

            System.out.println(
                    "Invalid input. Please enter valid numbers."
            );
        }
    }

    public static void findPayment() {

        try {

            System.out.print("Enter payment ID to search: ");
            int id = Integer.parseInt(scanner.nextLine());

            Payment payment = gateway.findById(id);

            if (payment == null) {

                System.out.println(
                        "Payment not found."
                );

            } else {

                System.out.println("Payment found:");
                payment.printReceipt();
            }

        } catch (NumberFormatException e) {

            System.out.println(
                    "Invalid ID. Please enter a number."
            );
        }
    }
}