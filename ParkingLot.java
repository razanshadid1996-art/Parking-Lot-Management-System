import java.time.Duration;
import java.time.LocalDateTime;

public class ParkingLot {

    private String lotID;
    private String name;
    private int totalSpots;
    private ParkingSpot[] parkingSpots;
    private double totalRevenue;

    private int ticketCounter;

    public ParkingLot(
            String id,
            String name,
            int total
    ) {

        if (total <= 0) {
            throw new IllegalArgumentException(
                    "Total spots must be greater than 0."
            );
        }

        lotID = id;
        this.name = name;
        totalSpots = total;
        totalRevenue = 0;
        ticketCounter = 1;

        parkingSpots =
                new ParkingSpot[total];

        for (int i = 0; i < total; i++) {

            parkingSpots[i] =
                    new ParkingSpot(
                            "S" + (i + 1)
                    );
        }
    }

    // ================= ADD VEHICLE =================

    public boolean addVehicle(Vehicle v) {

        if (v == null)
            return false;

        if (findVehicle(v.getPlateNumber()) != null)
            return false;

        for (int i = 0;
             i < parkingSpots.length;
             i++) {

            if (parkingSpots[i].isAvailable()) {

                return parkingSpots[i].parkVehicle(v);
            }
        }

        return false;
    }

    // ================= CREATE PAYMENT =================

    /*
     * Calculates the ticket and payment.
     *
     * The vehicle is NOT removed here.
     *
     * The ticket counter is also NOT increased here.
     */
    public Payment createPayment(
            String plateNumber
    ) {

        if (plateNumber == null)
            return null;

        for (int i = 0;
             i < parkingSpots.length;
             i++) {

            Vehicle v =
                    parkingSpots[i].getVehicle();

            if (v != null &&
                    v.getPlateNumber()
                            .equalsIgnoreCase(
                                    plateNumber
                            )) {

                LocalDateTime exitTime =
                        LocalDateTime.now();

                Duration duration =
                        Duration.between(
                                v.getEntryTime(),
                                exitTime
                        );

                // Maximum stay = 24 hours
                if (duration.toMinutes() > 24 * 60) {

                    System.out.println(
                            "Vehicle has stayed more than 24 hours."
                    );

                    return null;
                }

                /*
                 * Create ticket using the current
                 * ticket number.
                 *
                 * DO NOT increment ticketCounter here.
                 */
                Ticket ticket =
                        new Ticket(
                                "T" + ticketCounter,
                                v.getEntryTime(),
                                exitTime
                        );

                ticket.calculateFee(v);

                return new Payment(
                        ticket.getFee(),
                        "Cash",
                        ticket
                );
            }
        }

        return null;
    }

    // ================= COMPLETE EXIT =================

    /*
     * This method is called ONLY after successful payment.
     */
    public boolean completeExit(
            String plateNumber,
            double amount
    ) {

        if (plateNumber == null)
            return false;

        for (int i = 0;
             i < parkingSpots.length;
             i++) {

            Vehicle v =
                    parkingSpots[i].getVehicle();

            if (v != null &&
                    v.getPlateNumber()
                            .equalsIgnoreCase(
                                    plateNumber
                            )) {

                // Remove vehicle
                parkingSpots[i].removeVehicle();

                // Add revenue
                totalRevenue += amount;

                /*
                 * NOW the ticket has been successfully
                 * completed, so move to the next ID.
                 */
                ticketCounter++;

                return true;
            }
        }

        return false;
    }

    // ================= FIND VEHICLE =================

    public Vehicle findVehicle(
            String plateNumber
    ) {

        if (plateNumber == null)
            return null;

        for (int i = 0;
             i < parkingSpots.length;
             i++) {

            Vehicle v =
                    parkingSpots[i].getVehicle();

            if (v != null &&
                    v.getPlateNumber()
                            .equalsIgnoreCase(
                                    plateNumber
                            )) {

                return v;
            }
        }

        return null;
    }

    // ================= FIND VEHICLE SPOT =================

    public String findVehicleSpot(
            String plateNumber
    ) {

        if (plateNumber == null)
            return "Not Found";

        for (int i = 0;
             i < parkingSpots.length;
             i++) {

            Vehicle v =
                    parkingSpots[i].getVehicle();

            if (v != null &&
                    v.getPlateNumber()
                            .equalsIgnoreCase(
                                    plateNumber
                            )) {

                return parkingSpots[i].getSpotID();
            }
        }

        return "Not Found";
    }

    // ================= OCCUPIED COUNT =================

    public int getOccupiedSpotsCount() {

        return totalSpots -
                getAvailableSpotsCount();
    }

    // ================= AVAILABLE COUNT =================

    public int getAvailableSpotsCount() {

        int count = 0;

        for (int i = 0;
             i < parkingSpots.length;
             i++) {

            if (parkingSpots[i].isAvailable()) {
                count++;
            }
        }

        return count;
    }

    // ================= TOTAL REVENUE =================

    public double getTotalRevenue() {

        return totalRevenue;
    }

    // ================= SHOW AVAILABLE =================

    public void showAvailableSpots() {

        boolean found = false;

        for (int i = 0;
             i < parkingSpots.length;
             i++) {

            if (parkingSpots[i].isAvailable()) {

                System.out.println(
                        parkingSpots[i].getSpotID()
                );

                found = true;
            }
        }

        if (!found) {

            System.out.println(
                    "No available spots."
            );
        }
    }

    // ================= SHOW OCCUPIED =================

    public void showOccupiedSpots() {

        boolean found = false;

        for (int i = 0;
             i < parkingSpots.length;
             i++) {

            if (!parkingSpots[i].isAvailable()) {

                System.out.println(
                        parkingSpots[i].getSpotID()
                );

                found = true;
            }
        }

        if (!found) {

            System.out.println(
                    "No occupied spots."
            );
        }
    }
}