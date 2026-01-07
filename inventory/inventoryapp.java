import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class InventoryApp {
    private static final String DATA_FILE = "inventory.db";
    private Inventory inventory;
    private Scanner sc = new Scanner(System.in);

    public InventoryApp(Inventory inventory) {
        this.inventory = inventory;
    }

    public void run() {
        System.out.println("=== Inventory Management System (Console) ===");
        boolean running = true;
        while (running) {
            printMenu();
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1": createItem(); break;
                case "2": updateItem(); break;
                case "3": deleteItem(); break;
                case "4": searchItem(); break;
                case "5": listItems(); break;
                case "6": lowStockReport(); break;
                case "7": inventoryValueReport(); break;
                case "8": saveAndExit(); running = false; break;
                default: System.out.println("Invalid choice. Enter number 1-8.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n1. Add item\n2. Update item\n3. Delete item\n4. Search by name\n5. List all items\n6. Low-stock report\n7. Total inventory value\n8. Save & Exit");
        System.out.print("Choose: ");
    }

    private void createItem() {
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Category: ");
        String cat = sc.nextLine();
        int qty = readInt("Quantity: ");
        double price = readDouble("Unit price: ");
        Item it = inventory.addItem(name, cat, qty, price);
        System.out.println("Added: " + it);
    }

    private void updateItem() {
        int id = readInt("Enter item ID to update: ");
        Item it = inventory.getItem(id);
        if (it == null) { System.out.println("Item not found."); return; }
        System.out.println("Current: " + it);
        System.out.print("New name (leave blank to keep): ");
        String name = sc.nextLine();
        System.out.print("New category (leave blank to keep): ");
        String cat = sc.nextLine();
        String qStr;
        Integer qty = null;
        System.out.print("New quantity (leave blank to keep): ");
        qStr = sc.nextLine(); if (!qStr.isEmpty()) qty = Integer.parseInt(qStr);
        Double price = null;
        System.out.print("New unit price (leave blank to keep): ");
        String pStr = sc.nextLine(); if (!pStr.isEmpty()) price = Double.parseDouble(pStr);
        boolean ok = inventory.updateItem(id, name, cat, qty, price);
        if (ok) System.out.println("Updated: " + inventory.getItem(id));
        else System.out.println("Update failed.");
    }

    private void deleteItem() {
        int id = readInt("Enter item ID to delete: ");
        boolean ok = inventory.removeItem(id);
        System.out.println(ok ? "Deleted." : "Item not found.");
    }

    private void searchItem() {
        System.out.print("Search query: ");
        String q = sc.nextLine();
        List<Item> res = inventory.searchByName(q);
        if (res.isEmpty()) System.out.println("No items matched.");
        else res.forEach(System.out::println);
    }

    private void listItems() {
        List<Item> all = inventory.listAll();
        if (all.isEmpty()) { System.out.println("Inventory is empty."); return; }
        all.forEach(System.out::println);
    }

    private void lowStockReport() {
        int thresh = readInt("Low-stock threshold: ");
        List<Item> low = inventory.lowStockItems(thresh);
        if (low.isEmpty()) System.out.println("No low-stock items.");
        else {
            System.out.println("Low-stock items:");
            low.forEach(System.out::println);
        }
    }

    private void inventoryValueReport() {
        double val = inventory.totalInventoryValue();
        System.out.printf("Total inventory value: %.2f\n", val);
    }

    private void saveAndExit() {
        try {
            inventory.saveToFile(DATA_FILE);
            System.out.println("Saved to " + DATA_FILE + ". Goodbye!");
        } catch (IOException e) {
            System.err.println("Failed to save data: " + e.getMessage());
        }
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine();
            try { return Integer.parseInt(s.trim()); }
            catch (NumberFormatException e) { System.out.println("Enter an integer."); }
        }
    }

    private double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine();
            try { return Double.parseDouble(s.trim()); }
            catch (NumberFormatException e) { System.out.println("Enter a number."); }
        }
    }

    public static void main(String[] args) {
        Inventory inv = null;
        try { inv = Inventory.loadFromFile(DATA_FILE); System.out.println("Loaded existing inventory."); }
        catch (Exception e) { System.out.println("Starting new inventory. (no existing data)"); inv = new Inventory(); }
        InventoryApp app = new InventoryApp(inv);
        app.run();
    }
}
