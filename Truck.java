public class Truck extends Vehicle {

    private double weight;

    public Truck(
            String plate,
            Person owner,
            double weight
    ) {

        super(plate, owner);

        this.weight = weight;
    }

    @Override
    public void displayInfo() {

        super.displayInfo();

        System.out.println(
                "Weight: " + weight
        );
    }

    @Override
    public double calculateFee(double durationHours) {

        return durationHours * 5;
    }
}