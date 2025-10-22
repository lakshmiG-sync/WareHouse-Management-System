import java.util.ArrayList;
import java.util.Scanner;

public class WarehouseMain {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Item> items = new ArrayList<>();
    static ArrayList<Location> locations = new ArrayList<>();
    static ArrayList<InventoryRecord> inventoryRecords = new ArrayList<>();
    static ArrayList<PickList> pickLists = new ArrayList<>();
    static ArrayList<Pack> packs = new ArrayList<>();
    static ArrayList<Shipment> shipments = new ArrayList<>();

    // Helper to find inventory record
    private static InventoryRecord findInventoryRecord(String itemId, String locId) {
        for (InventoryRecord r : inventoryRecords) {
            if (r.getItem().getItemId().equals(itemId) && r.getLocation().getLocationId().equals(locId))
                return r;
        }
        return null;
    }

    private static void addItem() {
        System.out.print("Item ID: "); String id = sc.nextLine();
        System.out.print("Name: "); String name = sc.nextLine();
        System.out.print("Category: "); String cat = sc.nextLine();
        System.out.print("Quantity: "); int qty = Integer.parseInt(sc.nextLine());
        items.add(new Item(id, name, cat, qty));
        System.out.println("Item added");
    }

    private static void addLocation() {
        System.out.print("Location ID: "); String id = sc.nextLine();
        System.out.print("Zone: "); String zone = sc.nextLine();
        System.out.print("Rack: "); String rack = sc.nextLine();
        locations.add(new Location(id, zone, rack));
        System.out.println("Location added");
    }

    private static void adjustInventory() {
        if (items.isEmpty() || locations.isEmpty()) { System.out.println("Add items and locations first"); return; }
        System.out.print("Select Item ID: "); String itemId = sc.nextLine();
        System.out.print("Select Location ID: "); String locId = sc.nextLine();
        System.out.print("Quantity: "); int qty = Integer.parseInt(sc.nextLine());

        Item it = null; Location loc = null;
        for (Item i : items) if (i.getItemId().equals(itemId)) it = i;
        for (Location l : locations) if (l.getLocationId().equals(locId)) loc = l;

        if (it != null && loc != null) {
            InventoryRecord record = findInventoryRecord(itemId, locId);
            if (record != null) {
                record.addStock(qty);
            } else {
                inventoryRecords.add(new InventoryRecord(it, loc, qty));
            }
            System.out.println("Inventory adjusted");
        }
    }

    private static void createPickList() throws InsufficientStockException {
        if (items.isEmpty() || locations.isEmpty()) { System.out.println("Add items and locations first"); return; }

        System.out.print("PickList ID: "); 
        String pickListId = sc.nextLine();
        PickList pl = new PickList(pickListId);

        System.out.print("Item ID for pick task: "); String itemId = sc.nextLine();
        System.out.print("Location ID for pick task: "); String locId = sc.nextLine();
        System.out.print("Quantity to pick: "); int qty = Integer.parseInt(sc.nextLine());

        Item it = null; Location loc = null;
        for (Item i : items) if (i.getItemId().equals(itemId)) it = i;
        for (Location l : locations) if (l.getLocationId().equals(locId)) loc = l;

        if (it != null && loc != null) {
            InventoryRecord record = findInventoryRecord(itemId, locId);
            if (record == null) {
                System.out.println("No inventory record found for this item at this location");
                return;
            }
            PickTask task = new PickTask(it, loc, qty);
            pl.addTask(task, record);
            pickLists.add(pl);
            System.out.println("PickList created with 1 task");
        }
    }

    private static void recordPick() {
        if (pickLists.isEmpty()) { System.out.println("No PickLists available"); return; }
        PickList pl = pickLists.get(0);
        for (PickTask t : pl.getPickTasks()) {
            InventoryRecord record = findInventoryRecord(t.getItem().getItemId(), t.getLocation().getLocationId());
            if (record == null) { System.out.println("Inventory record not found for " + t.getItem().getItemId()); continue; }
            try { t.executePick(record); } catch (Exception e) { System.out.println(e.getMessage()); }
        }
        System.out.println("Pick recorded for PickList: " + pl.getPickListId());
    }

    private static void createPack() {
        if (pickLists.isEmpty()) { System.out.println("No PickLists available"); return; }
        PickList pl = pickLists.get(0);
        Pack pack = new Pack("PACK1", pl);
        try { 
            pack.seal(); 
            packs.add(pack);
            System.out.println("Pack created and sealed");
        } catch (InvalidOperationException e) { System.out.println(e.getMessage()); }
    }

    private static void shipOrder() {
        if (packs.isEmpty()) { System.out.println("No packs available"); return; }
        Pack pack = packs.get(0);
        try {
            Shipment shipment = new Shipment("SHIP1", pack, "Destination");
            shipment.closeShipment();
            shipments.add(shipment);
            System.out.println("Shipment created and closed");
        } catch (InvalidOperationException e) { System.out.println(e.getMessage()); }
    }

    private static void inventorySummary() {
        System.out.println("Inventory Summary:");
        for (InventoryRecord r : inventoryRecords) {
            System.out.println(r.getItem().getName() + " @ " + r.getLocation().getLocationId() + " Qty: " + r.getStockLevel());
        }
    }

    public static void main(String[] args) {
        int choice = 0;
        while (choice != 9) {
            System.out.println("\n1.Add Item 2.Add Location 3.Adjust Inventory 4.Create Pick List");
            System.out.println("5.Record Pick 6.Create Pack 7.Ship Order 8.Inventory Summary 9.Exit");
            System.out.print("Choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1: addItem(); break;
                case 2: addLocation(); break;
                case 3: adjustInventory(); break;
                case 4: try { createPickList(); } catch (InsufficientStockException e) { System.out.println(e.getMessage()); } break;
                case 5: recordPick(); break;
                case 6: createPack(); break;
                case 7: shipOrder(); break;
                case 8: inventorySummary(); break;
                case 9: System.out.println("Exiting"); break;
                default: System.out.println("Invalid choice"); break;
            }
        }
    }
}
