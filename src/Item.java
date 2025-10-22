public class Item {
    private String itemId;
    private String name;
    private String category;
    private int quantity;

    public Item(String itemId, String name, String category, int quantity) {
        this.itemId = itemId;
        this.name = name;
        this.category = category;
        this.quantity = quantity;
    }

    public String getItemId() { return itemId; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    @Override
    public String toString() {
        return itemId + " - " + name + " (" + category + ") Qty:" + quantity;
    }
}
