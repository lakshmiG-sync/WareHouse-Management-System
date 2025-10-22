public class Location {
    private String locationId;
    private String zone;
    private String rackNumber;

    public Location(String locationId, String zone, String rackNumber) {
        this.locationId = locationId;
        this.zone = zone;
        this.rackNumber = rackNumber;
    }

    public String getLocationId() { return locationId; }
    public String getZone() { return zone; }
    public String getRackNumber() { return rackNumber; }
    @Override
    public String toString() {
        return locationId + " [Zone:" + zone + ", Rack:" + rackNumber + "]";
    }
}
