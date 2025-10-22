public class PickTask {
    private Item item;
    private Location location;
    private int quantityToPick;
    private boolean completed;

    public PickTask(Item item, Location location, int quantityToPick) {
        this.item = item;
        this.location = location;
        this.quantityToPick = quantityToPick;
        this.completed = false;
    }

    public Item getItem() { return item; }
    public Location getLocation() { return location; }
    public int getQuantityToPick() { return quantityToPick; }
    public boolean isCompleted() { return completed; }

    public void executePick(InventoryRecord record) throws InsufficientStockException, InvalidOperationException {
        if (!record.getItem().getItemId().equals(item.getItemId())) throw new InvalidOperationException("Record item mismatch");
        if (!record.getLocation().getLocationId().equals(location.getLocationId())) throw new InvalidOperationException("Record location mismatch");
        record.reduceStock(quantityToPick);
        completed = true;
    }

    @Override
    public String toString() {
        return item.getItemId() + " x" + quantityToPick + " from " + location.getLocationId() + " Done:" + completed;
    }
}
