public class Product {
    private final String id, name;
    private final double price;
    public Product(String id, String name, double price) { this.id=id; this.name=name; this.price=price; }
    public String getId(){ return id; }
    public String getName(){ return name; }
    public double getPrice(){ return price; }
    public String toString(){ return String.format("%-8s %-24s Rs. %.2f", id, name, price); }
}
