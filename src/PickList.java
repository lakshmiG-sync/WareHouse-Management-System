import java.util.ArrayList;

public class PickList {
    private String pickListId;
    private ArrayList<PickTask> tasks;

    public PickList(String pickListId) {
        this.pickListId = pickListId;
        this.tasks = new ArrayList<>();
    }

    public String getPickListId() { return pickListId; }
    public ArrayList<PickTask> getPickTasks() { return tasks; }

    public void addTask(PickTask task, InventoryRecord record) throws InsufficientStockException {
        if (!record.hasSufficientStock(task.getQuantityToPick())) throw new InsufficientStockException("Insufficient stock to add task");
        tasks.add(task);
    }

    public void executeAll(ArrayList<InventoryRecord> inventory) throws InsufficientStockException, InvalidOperationException {
        for (PickTask t : tasks) {
            InventoryRecord rec = findRecord(inventory, t.getItem().getItemId(), t.getLocation().getLocationId());
            if (rec == null) throw new InvalidOperationException("Inventory record not found for task");
            t.executePick(rec);
        }
    }
    public boolean isCompleted() {
        for (PickTask task : tasks) {
            if (!task.isCompleted()) return false;
        }
        return true;
    }


    private InventoryRecord findRecord(ArrayList<InventoryRecord> inventory, String itemId, String locationId) {
        for (InventoryRecord r : inventory) {
            if (r.getItem().getItemId().equals(itemId) && r.getLocation().getLocationId().equals(locationId)) return r;
        }
        return null;
    }

    @Override
    public String toString() {
        return "PickList " + pickListId + " Tasks:" + tasks.size();
    }
}
