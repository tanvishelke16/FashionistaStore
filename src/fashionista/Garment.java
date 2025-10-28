package fashionista;

import java.text.DecimalFormat;

public class Garment {
    private int id;
    private String name;
    private String type;
    private int stock;
    private double price;

    public Garment(int id, String name, String type, int stock, double price) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.stock = stock;
        this.price = price;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        DecimalFormat df = new DecimalFormat("0.00");
        return String.format("ID: %d | Name: %s | Type: %s | Stock: %d | Price: %s",
                id, name, type, stock, df.format(price));
    }
}
