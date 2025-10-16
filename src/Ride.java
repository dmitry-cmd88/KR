public class Ride {
    private int id;
    private String pickupTime;
    private String pickupAddress;
    private String destinationAddress;
    private double cost;

    public Ride(int id, String pickupTime, String pickupAddress, String destinationAddress, double cost) {
        this.id = id;
        this.pickupTime = pickupTime;
        this.pickupAddress = pickupAddress;
        this.destinationAddress = destinationAddress;
        this.cost = cost;
    }

    public int getId() {
        return id;
    }

    public String getPickupTime() {
        return pickupTime;
    }

    public String getPickupAddress() {
        return pickupAddress;
    }

    public String getDestinationAddress() {
        return destinationAddress;
    }

    public double getCost() {
        return cost;
    }
}