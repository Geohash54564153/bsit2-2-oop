public class InsufficientFundsException extends Exception {


    // Stores the amount of money that is missing
    private final double shortfall;

    // Constructor receives the shortfall
    public InsufficientFundsException(double shortfall) {


        // Create a readable error message
        super("Insufficient funds. You are short by PHP "
                + String.format("%.2f", shortfall));


        // Store the shortfall
        this.shortfall = shortfall;
    }


    // Getter for the shortfall
    public double getShortfall() {
        return shortfall;
    }
}