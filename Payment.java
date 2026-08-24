public class Payment {

    private double amount;
    private String paymentMethod;
    private Ticket ticket;
    private boolean paid;

    public Payment(
            double amount,
            String method,
            Ticket ticket
    ) {

        this.amount = amount;
        paymentMethod = method;
        this.ticket = ticket;
        paid = false;
    }

    public void setPaymentMethod(
            String paymentMethod
    ) {

        this.paymentMethod = paymentMethod;
    }

    public boolean pay() {

        if (paid)
            return false;

        if (paymentMethod == null ||
                (!paymentMethod.equals("Cash") &&
                        !paymentMethod.equals("Card"))) {

            return false;
        }

        if (amount < 0)
            return false;

        paid = true;

        System.out.println(
                "\nPayment Successful"
        );

        System.out.printf(
                "Paid: %.2f using %s%n",
                amount,
                paymentMethod
        );

        return true;
    }

    public boolean isPaid() {

        return paid;
    }

    public double getAmount() {

        return amount;
    }

    public void printReceipt() {

        System.out.println(
                "\n===== Receipt ====="
        );

        ticket.printTicket();

        System.out.println(
                "Payment Method: " +
                        paymentMethod
        );

        System.out.printf(
                "Amount Paid: %.2f%n",
                amount
        );

        System.out.println(
                "Payment Status: " +
                        (paid ? "Paid" : "Not Paid")
        );
    }
}