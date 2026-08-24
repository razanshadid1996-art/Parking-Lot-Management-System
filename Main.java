import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ParkingLot parkingLot =
                new ParkingLot(
                        "P1",
                        "Main Parking",
                        10
                );

        int choice;

        do {

            System.out.println(
                    "\n===== Parking Lot Management System ====="
            );

            System.out.println("1. Park Vehicle");
            System.out.println("2. Exit Vehicle");
            System.out.println("3. Search Vehicle");
            System.out.println("4. Show Available Spots");
            System.out.println("5. Show Occupied Spots");
            System.out.println("6. Show Number of Vehicles");
            System.out.println("7. Show Total Revenue");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");

            choice = input.nextInt();

            switch (choice) {

                // ================= PARK VEHICLE =================
                case 1:

                    System.out.println("\nChoose Vehicle Type:");
                    System.out.println("1. Car");
                    System.out.println("2. Truck");
                    System.out.println("3. Motorcycle");

                    System.out.print("Enter type: ");
                    int type = input.nextInt();

                    if (type < 1 || type > 3) {

                        System.out.println(
                                "Invalid vehicle type."
                        );

                        break;
                    }

                    System.out.print("Plate Number: ");
                    String plate = input.next();

                    if (plate.trim().isEmpty()) {

                        System.out.println(
                                "Plate number cannot be empty."
                        );

                        break;
                    }

                    if (parkingLot.findVehicle(plate) != null) {

                        System.out.println(
                                "Vehicle with this plate already exists!"
                        );

                        break;
                    }

                    input.nextLine();

                    System.out.print("Owner Name: ");
                    String ownerName = input.nextLine().trim();

                    if (ownerName.isEmpty()) {

                        System.out.println(
                                "Owner name cannot be empty."
                        );

                        break;
                    }

                    // ================= OWNER TYPE =================

                    System.out.println("\nOwner Type:");
                    System.out.println("1. Student");
                    System.out.println("2. Employee");
                    System.out.println("3. Regular");

                    System.out.print("Enter owner type: ");
                    int ownerChoice = input.nextInt();

                    Person owner;

                    if (ownerChoice == 1) {

                        owner = new Student(ownerName);

                    } else if (ownerChoice == 2) {

                        owner = new Employee(ownerName);

                    } else if (ownerChoice == 3) {

                        owner = new Regular(ownerName);

                    } else {

                        System.out.println(
                                "Invalid owner type."
                        );

                        break;
                    }

                    Vehicle vehicle = null;

                    // ================= CAR =================

                    if (type == 1) {

                        System.out.print("Number of Doors: ");
                        int doors = input.nextInt();

                        if (doors <= 0) {

                            System.out.println(
                                    "Invalid number of doors."
                            );

                            break;
                        }

                        vehicle =
                                new Car(
                                        plate,
                                        owner,
                                        doors
                                );

                    }

                    // ================= TRUCK =================

                    else if (type == 2) {

                        System.out.print("Truck Weight: ");
                        double weight = input.nextDouble();

                        if (weight <= 0) {

                            System.out.println(
                                    "Invalid truck weight."
                            );

                            break;
                        }

                        vehicle =
                                new Truck(
                                        plate,
                                        owner,
                                        weight
                                );
                    }

                    // ================= MOTORCYCLE =================

                    else {

                        System.out.print(
                                "Has Helmet Box (true/false): "
                        );

                        String boxInput = input.next();

                        if (!boxInput.equalsIgnoreCase("true") &&
                                !boxInput.equalsIgnoreCase("false")) {

                            System.out.println(
                                    "Invalid value. Enter true or false."
                            );

                            break;
                        }

                        boolean box =
                                Boolean.parseBoolean(boxInput);

                        vehicle =
                                new Motorcycle(
                                        plate,
                                        owner,
                                        box
                                );
                    }

                    // ================= PARK =================

                    if (parkingLot.addVehicle(vehicle)) {

                        System.out.println(
                                "Vehicle parked successfully."
                        );

                        System.out.println(
                                "Entry time is recorded automatically."
                        );

                    } else {

                        System.out.println(
                                "Parking is full."
                        );
                    }

                    break;

                // ================= EXIT VEHICLE =================

                case 2:

                    System.out.print(
                            "Enter Plate Number: "
                    );

                    String exitPlate = input.next();

                    Vehicle exitingVehicle =
                            parkingLot.findVehicle(exitPlate);

                    if (exitingVehicle == null) {

                        System.out.println(
                                "Vehicle not found."
                        );

                        break;
                    }

                    /*
                     * We calculate the payment first.
                     * The vehicle is NOT removed yet.
                     */
                    Payment payment =
                            parkingLot.createPayment(exitPlate);

                    if (payment == null) {

                        System.out.println(
                                "Vehicle has stayed more than 24 hours."
                        );

                        break;
                    }

                    // ================= PAYMENT METHOD =================

                    System.out.println(
                            "\nChoose Payment Method:"
                    );

                    System.out.println("1. Cash");
                    System.out.println("2. Card");

                    System.out.print("Enter payment method: ");

                    int payChoice = input.nextInt();

                    String method;

                    if (payChoice == 1) {

                        method = "Cash";

                    } else if (payChoice == 2) {

                        method = "Card";

                    } else {

                        System.out.println(
                                "Invalid payment method."
                        );

                        /*
                         * Vehicle remains parked because payment
                         * was not completed.
                         */
                        break;
                    }

                    payment.setPaymentMethod(method);

                    if (payment.pay()) {

                        /*
                         * Vehicle is removed ONLY after
                         * successful payment.
                         */
                        parkingLot.completeExit(
                                exitPlate,
                                payment.getAmount()
                        );

                        payment.printReceipt();

                    } else {

                        System.out.println(
                                "Payment failed."
                        );
                    }

                    break;

                // ================= SEARCH VEHICLE =================

                case 3:

                    System.out.print(
                            "Enter Plate Number: "
                    );

                    String searchPlate = input.next();

                    Vehicle found =
                            parkingLot.findVehicle(searchPlate);

                    if (found != null) {

                        System.out.println(
                                "\nVehicle Information:"
                        );

                        found.displayInfo();

                        System.out.println(
                                "Parking Spot: " +
                                        parkingLot.findVehicleSpot(
                                                searchPlate
                                        )
                        );

                    } else {

                        System.out.println(
                                "Vehicle not found."
                        );
                    }

                    break;

                // ================= AVAILABLE SPOTS =================

                case 4:

                    System.out.println(
                            "\nAvailable Spots:"
                    );

                    parkingLot.showAvailableSpots();

                    break;

                // ================= OCCUPIED SPOTS =================

                case 5:

                    System.out.println(
                            "\nOccupied Spots:"
                    );

                    parkingLot.showOccupiedSpots();

                    break;

                // ================= NUMBER OF VEHICLES =================

                case 6:

                    System.out.println(
                            "Number of Vehicles: " +
                                    parkingLot.getOccupiedSpotsCount()
                    );

                    break;

                // ================= TOTAL REVENUE =================

                case 7:

                    System.out.println(
                            "Total Revenue: " +
                                    parkingLot.getTotalRevenue()
                    );

                    break;

                // ================= EXIT PROGRAM =================

                case 0:

                    System.out.println(
                            "Program Ended."
                    );

                    break;

                default:

                    System.out.println(
                            "Invalid Choice."
                    );
            }

        } while (choice != 0);

        input.close();
    }
}