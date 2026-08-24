import java.time.Duration;
import java.time.LocalDateTime;

public class Ticket {

    private String ticketID;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private double fee;

    public Ticket(
            String id,
            LocalDateTime entry,
            LocalDateTime exit
    ) {

        ticketID = id;
        entryTime = entry;
        exitTime = exit;
        fee = 0;
    }

    public double calculateDuration() {

        Duration duration =
                Duration.between(
                        entryTime,
                        exitTime
                );

        return duration.toMinutes() / 60.0;
    }

    public void calculateFee(Vehicle v) {

        double duration =
                calculateDuration();

        /*
         * Every started hour is charged as a full hour.
         * Minimum charged duration is 1 hour.
         */
        double chargedHours =
                Math.max(1, Math.ceil(duration));

        double originalFee =
                v.calculateFee(chargedHours);

        fee =
                v.applyDiscount(originalFee);
    }

    public double getFee() {

        return fee;
    }

    public void printTicket() {

        System.out.println(
                "\n===== Ticket ====="
        );

        System.out.println(
                "Ticket ID: " + ticketID
        );

        System.out.println(
                "Entry Time: " + entryTime
        );

        System.out.println(
                "Exit Time: " + exitTime
        );

        System.out.printf(
                "Duration: %.2f hours%n",
                calculateDuration()
        );

        System.out.printf(
                "Final Fee: %.2f%n",
                fee
        );
    }
}