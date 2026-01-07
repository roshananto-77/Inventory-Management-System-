import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class Inventory implements Serializable {
    private static final long serialVersionUID = 1L;

    private Map<Integer, Item> items = new HashMap<>();
    private int nextId = 1;

    public Inventory() {}

    public Item addItem(String name, String category, int quantity, double unitPrice) {
        int id = nextId++;
        Item it = new Item(id, name, category, quantity, unitPrice);
        items.put(id, it);
        return it;
    }

    public boolean updateItem(int id, String name, String category, Integer quantity, Double unitPrice) {
        Item it = items.get(id);
        if (it == null) return false;
        if (name != null && !name.isEmpty()) it.setName(name);
        if (category != null && !category.isEmpty()) it.setCategory(category);
        if (quantity != null) it.setQuantity(quantity);
        if (unitPrice != null) it.setUnitPrice(unitPrice);
        return true;
    }

    public boolean removeItem(int id) {
        return items.remove(id) != null;
    }

    public Item getItem(int id) {
        return items.get(id);
    }

    public List<Item> searchByName(String query) {
        String q = query.toLowerCase();
        return items.values().stream()
                .filter(i -> i.getName().toLowerCase().contains(q))
                .collect(Collectors.toList());
    }

    public List<Item> listAll() {
        return items.values().stream()
                .sorted(Comparator.comparingInt(Item::getId))
                .collect(Collectors.toList());
    }

    public List<Item> lowStockItems(int threshold) {
        return items.values().stream()
                .filter(i -> i.getQuantity() <= threshold)
                .sorted(Comparator.comparingInt(Item::getQuantity))
                .collect(Collectors.toList());
    }

    public double totalInventoryValue() {
        return items.values().stream().mapToDouble(Item::getTotalValue).sum();
    }

    public void saveToFile(String path) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(path))) {
            oos.writeObject(this);
        }
    }

    public static Inventory loadFromFile(String path) throws IOException, ClassNotFoundException {
        File f = new File(path);
        if (!f.exists()) return new Inventory();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(path))) {
            return (Inventory) ois.readObject();
        }
    }
}
