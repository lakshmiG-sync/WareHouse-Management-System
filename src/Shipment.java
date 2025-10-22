import java.time.LocalDate;

public class Shipment {
    private String shipmentId;
    private Pack pack;
    private String destination;
    private LocalDate shipDate;
    private boolean closed;

    public Shipment(String shipmentId, Pack pack, String destination) throws InvalidOperationException {
        if (!pack.isSealed()) throw new InvalidOperationException("Pack must be sealed before shipment");
        this.shipmentId = shipmentId;
        this.pack = pack;
        this.destination = destination;
        this.shipDate = LocalDate.now();
        this.closed = false;
    }

    public String getShipmentId() { return shipmentId; }
    public Pack getPack() { return pack; }
    public boolean isClosed() { return closed; }

    public void closeShipment() throws InvalidOperationException {
        if (!pack.isSealed()) throw new InvalidOperationException("Pack not sealed");
        closed = true;
    }

    @Override
    public String toString() {
        return "Shipment " + shipmentId + " To:" + destination + " Date:" + shipDate + " Closed:" + closed;
    }
}
