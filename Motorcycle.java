public class Motorcycle extends Vehicle {

    private boolean hasHelmetBox;

    public Motorcycle(
            String plate,
            Person owner,
            boolean box
    ) {

        super(plate, owner);

        hasHelmetBox = box;
    }

    @Override
    public void displayInfo() {

        super.displayInfo();

        System.out.println(
                "Helmet Box: " + hasHelmetBox
        );
    }

    @Override
    public double calculateFee(double durationHours) {

        return durationHours * 2;
    }
}