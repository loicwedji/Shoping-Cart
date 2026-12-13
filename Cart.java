import java.util.HashMap;
import java.util.Map;

class Cart {
    private final Map<String, Product> inventory;
    private final Map<String, Integer> items;
    private long balance;
    private String discountCode = "";

    public Cart(Map<String, Product> inventory) {
        this.inventory = Map.copyOf(inventory);
        this.items = new HashMap<>();
        this.balance = 0;
    }

    public void addProduct(String id, int quantity) {
        validateProduct(id);

        if (quantity <= 0) {
            throw new IllegalArgumentException("Invalid quantity");
        }

        Product product = inventory.get(id);

        int newQuantity = Math.addExact(
                items.getOrDefault(id, 0), quantity
        );

        long cost = Math.multiplyExact(product.getPrice(), quantity);

        balance = Math.addExact(balance, cost);
        items.put(id, newQuantity);
    }

    public void removeProduct(String id) {
        if (!items.containsKey(id)) {
            throw new IllegalArgumentException("Product not in cart");
        }

        int quantity = items.remove(id);
        balance -= inventory.get(id).getPrice() * quantity;
    }

    public void updateProduct(String id, int quantity) {
        if (!items.containsKey(id)) {
            throw new IllegalArgumentException("Product not in cart");
        }

        if (quantity < 0) {
            throw new IllegalArgumentException("Invalid quantity");
        }

        if (quantity == 0) {
            removeProduct(id);
            return;
        }

        int oldQuantity = items.get(id);
        int difference = quantity - oldQuantity;

        long adjustment = Math.multiplyExact(
                inventory.get(id).getPrice(), difference
        );

        balance = Math.addExact(balance, adjustment);
        items.put(id, quantity);
    }

    // Apply one discount at a time
    public void applyDiscount(String code) {
        if (!discountCode.isEmpty()) {
            throw new IllegalArgumentException(
                    "A discount is already applied"
            );
        }

        if (!"BIG50".equals(code) && !"B2G1".equals(code)) {
            throw new IllegalArgumentException("Invalid discount code");
        }

        discountCode = code;
    }

    // Calculate discount based on the current cart
    public long calculateDiscount() {
        switch (discountCode) {

            case "BIG50":
                if (balance >= 20000) {
                    return 5000;
                }
                break;

            case "B2G1":
                int quantity = items.getOrDefault("TSHIRT", 0);

                if (quantity >= 3) {
                    int freeItems = quantity / 3;
                    long price = inventory.get("TSHIRT").getPrice();

                    return freeItems * price;
                }
                break;
        }

        return 0;
    }

    public void removeDiscount() {
        discountCode = "";
    }

    public long getSubtotal() {
        return balance;
    }

    // Final balance after discount
    public long getBalance() {
        return balance - calculateDiscount();
    }

    public Map<String, Integer> getItems() {
        return Map.copyOf(items);
    }

    private void validateProduct(String id) {
        if (id == null || !inventory.containsKey(id)) {
            throw new IllegalArgumentException("Product does not exist");
        }
    }

    public void clearCart() {
        items.clear();
        balance = 0;
        discountCode = "";
    }
}