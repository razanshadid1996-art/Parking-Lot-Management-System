public class ParkingSpot {

    private String spotID;
    private boolean isOccupied;
    private Vehicle vehicle;

    public ParkingSpot(String id) {

        spotID = id;
        isOccupied = false;
        vehicle = null;
    }

    public Vehicle getVehicle() {

        return vehicle;
    }

    public String getSpotID() {

        return spotID;
    }

    public boolean parkVehicle(Vehicle v) {

        if (isOccupied || v == null)
            return false;

        vehicle = v;
        isOccupied = true;

        return true;
    }

    public void removeVehicle() {

        vehicle = null;
        isOccupied = false;
    }

    public boolean isAvailable() {

        return !isOccupied;
    }
}