public class InventoryRecord {
    private Item item;
    private Location location;
    private int stockLevel;

    public InventoryRecord(Item item, Location location, int stockLevel) {
        this.item = item;
        this.location = location;
        this.stockLevel = stockLevel;
    }

    public Item getItem() { return item; }
    public Location getLocation() { return location; }
    public int getStockLevel() { return stockLevel; }

    public boolean hasSufficientStock(int qty) {
        return stockLevel >= qty;
    }

    public void addStock(int qty) {
        if (qty <= 0) throw new IllegalArgumentException("Quantity must be positive");
        stockLevel += qty;
    }

    public void reduceStock(int qty) throws InsufficientStockException {
        if (qty <= 0) throw new IllegalArgumentException("Quantity must be positive");
        if (qty > stockLevel) throw new InsufficientStockException("Insufficient stock at location " + location.getLocationId());
        stockLevel -= qty;
    }

    @Override
    public String toString() {
        return item.getItemId() + " @ " + location.getLocationId() + " : " + stockLevel;
    }
}
