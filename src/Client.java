public class Client {
    private int rideId;
    private String name;
    private String pickupTime;
    private String pickupAddress;
    private String destinationAddress;
    private double cost;

    public Client(int rideId, String name, String pickupTime, String pickupAddress, String destinationAddress, double cost) {
        this.rideId = rideId;
        this.name = name;
        this.pickupTime = pickupTime;
        this.pickupAddress = pickupAddress;
        this.destinationAddress = destinationAddress;
        this.cost = cost;
    }

    public int getRideId() {
        return rideId;
    }

    public String getName() {
        return name;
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

    @Override
    public String toString() {
        return rideId + "," + name + "," + pickupTime + "," + pickupAddress + "," + destinationAddress + "," + cost;
    }

    public static Client fromString(String line) {
        String[] parts = line.split(",");
        return new Client(
                Integer.parseInt(parts[0]),
                parts[1],
                parts[2],
                parts[3],
                parts[4],
                Double.parseDouble(parts[5])
        );
    }
}