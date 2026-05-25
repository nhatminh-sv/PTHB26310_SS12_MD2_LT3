class FruitTea extends Drink {
    private String fruit; // loại trái cây

    public FruitTea(String id, String name, double price, String fruit) {
        super(id, name, price);
        this.fruit = fruit;
    }

    public String getFruit() { return fruit; }

    @Override
    public String prepare() { return "Lắc với đá và trái cây tươi"; }

    @Override
    public String getCategory() { return "Trà trái cây"; }

    @Override
    public String toString() {
        return String.format("[TT] %s | Trái cây: %s", super.toString(), fruit);
    }
}