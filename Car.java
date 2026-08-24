public class Car extends Vehicle {

    private int numberOfDoors;

    public Car(
            String plate,
            Person owner,
            int doors
    ) {

        super(plate, owner);

        numberOfDoors = doors;
    }

    @Override
    public void displayInfo() {

        super.displayInfo();

        System.out.println(
                "Doors: " + numberOfDoors
        );
    }

    @Override
    public double calculateFee(double durationHours) {

        return durationHours * 3;
    }
}