import java.io.Serializable;

public class Item implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String name;
    private String category;
    private int quantity;
    private double unitPrice;

    public Item(int id, String name, String category, int quantity, double unitPrice) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public int getQuantity() { return quantity; }
    public double getUnitPrice() { return unitPrice; }

    public void setName(String name) { this.name = name; }
    public void setCategory(String category) { this.category = category; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }

    public double getTotalValue() {
        return unitPrice * quantity;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | %-20s | Cat: %-10s | Qty: %4d | Unit: %.2f | Value: %.2f",
                id, name, category, quantity, unitPrice, getTotalValue());
    }
}
