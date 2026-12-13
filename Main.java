import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        Map<String, Product> inventory = new HashMap<>();

        inventory.put("TSHIRT", new Product("TSHIRT", "T-Shirt", 2500));
        inventory.put("SHOES", new Product("SHOES", "Shoes", 15000));

        Cart cart = new Cart(inventory);

        // Test BIG50
        cart.addProduct("SHOES", 1);
        cart.addProduct("TSHIRT", 2);

        cart.applyDiscount("BIG50");

        System.out.println(cart.getSubtotal());       // 20000 ($200)
        System.out.println(cart.calculateDiscount()); // 5000 ($50)
        System.out.println(cart.getBalance());        // 15000 ($150)

        // Remove an item, subtotal falls below $200
        cart.removeProduct("SHOES");

        System.out.println(cart.getBalance()); // 5000 ($50)

        // Test B2G1
        cart.removeDiscount();
        cart.applyDiscount("B2G1");

        cart.updateProduct("TSHIRT", 6);

        System.out.println(cart.getSubtotal());       // 15000 ($150)
        System.out.println(cart.calculateDiscount()); // 5000 ($50)
        System.out.println(cart.getBalance());        // 10000 ($100)

        // Attempt to stack discounts
        try {
            cart.applyDiscount("BIG50");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            // A discount is already applied
        }
    }
}