class Coffee extends Drink {
    private String roastLevel; // Light / Medium / Dark

    public Coffee(String id, String name, double price, String roastLevel) {
        super(id, name, price);
        this.roastLevel = roastLevel;
    }

    public String getRoastLevel() { return roastLevel; }

    @Override
    public String prepare() { return "Pha bằng máy"; }

    @Override
    public String getCategory() { return "Cà phê"; }

    @Override
    public String toString() {
        return String.format("[CF] %s | Rang: %s", super.toString(), roastLevel);
    }
}