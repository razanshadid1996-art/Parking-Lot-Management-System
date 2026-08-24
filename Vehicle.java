import java.time.LocalDateTime;

public abstract class Vehicle {

    private String plateNumber;
    private Person owner;
    private LocalDateTime entryTime;

    public Vehicle(String plateNumber, Person owner) {

        this.plateNumber = plateNumber;
        this.owner = owner;
        this.entryTime = LocalDateTime.now();
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public Person getOwner() {
        return owner;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public double applyDiscount(double fee) {

        return fee - (fee * owner.getDiscount());
    }

    public void displayInfo() {

        System.out.println(
                "Plate: " + plateNumber
        );

        System.out.println(
                "Owner: " + owner.getName()
        );

        System.out.println(
                "Owner Type: " + owner.getType()
        );

        System.out.println(
                "Entry Time: " + entryTime
        );
    }

    public abstract double calculateFee(double durationHours);
}