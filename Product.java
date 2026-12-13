class Product {
    private final String id;
    private final String name;
    private final long price;

    public Product(String id, String name, long price) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Invalid product ID");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Invalid product name");
        }

        if (price <= 0) {
            throw new IllegalArgumentException("Invalid price");
        }

        this.id = id;
        this.name = name;
        this.price = price;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public long getPrice() {
        return price;
    }
}