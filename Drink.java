abstract class Drink implements IPromotion {
    protected String id;
    protected String name;
    protected double price;

    public Drink(String id, String name, double price) {
        this.id    = id;
        this.name  = name;
        this.price = price;
    }

    public String getId()    { return id; }
    public String getName()  { return name; }
    public double getPrice() { return price; }
    public void   setPrice(double price) { this.price = price; }
    public void   setName(String name)   { this.name  = name; }

    public abstract String prepare();
    public abstract String getCategory();

    /** IPromotion — giảm giá theo % */
    @Override
    public void applyDiscount(double percentage) {
        if (percentage <= 0 || percentage >= 100) return;
        price = price * (1 - percentage / 100.0);
    }

    @Override
    public String toString() {
        return String.format("%-6s | %-24s | %-32s | %,10.0f VNĐ",
                id, name, prepare(), price);
    }
}