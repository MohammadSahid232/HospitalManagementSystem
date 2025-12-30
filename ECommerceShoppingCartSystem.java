import java.util.HashMap;
import java.util.Map;

class Product {
    private int productId;
    private String name;
    private double price;
    private int stockQuantity;

    public Product(int productId, String name, double price, int stockQuantity) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }
    public void getDetails() {
        System.out.println("Product ID: " + productId + ", Name: " + name + ", Price: $" + price + ", Stock: " + stockQuantity);
    }

    //  Checks if the product is available in stock.
    
    public boolean checkAvailability(int quantity) {
        return stockQuantity >= quantity;
    }

    public void reduceStock(int quantity) {
        if(quantity <= stockQuantity){
            stockQuantity -= quantity;
        }
    }

    public double getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }
}

//  Represents a shopping cart for a customer.
 
class ShoppingCart {
    private HashMap<Product, Integer> cartItems;
    private double totalPrice;

    public ShoppingCart() {
        cartItems = new HashMap<>();
        totalPrice = 0.0;
    }

    //  Adds a product with specified quantity to the cart.
     
    public void addProduct(Product product, int quantity) {
        if(product.checkAvailability(quantity)) {
            cartItems.put(product, cartItems.getOrDefault(product, 0) + quantity);
            product.reduceStock(quantity);
            System.out.println(quantity + " x " + product.getName() + " added to cart.");
        } else {
            System.out.println("Sorry, " + product.getName() + " is out of stock or insufficient quantity.");
        }
    }

    //  Removes a product from the cart.
 
    public void removeProduct(Product product) {
        if(cartItems.containsKey(product)) {
            cartItems.remove(product);
            System.out.println(product.getName() + " removed from cart.");
        } else {
            System.out.println(product.getName() + " is not in the cart.");
        }
    }

    public void calculateTotalPrice() {
        totalPrice = 0.0;
        for(Map.Entry<Product, Integer> entry : cartItems.entrySet()) {
            totalPrice += entry.getKey().getPrice() * entry.getValue();
        }
    }

    // Views all items in the cart
    public void viewCartItems() {
        if(cartItems.isEmpty()) {
            System.out.println("Your cart is empty.");
        } else {
            System.out.println("Cart Items:");
            for(Map.Entry<Product, Integer> entry : cartItems.entrySet()) {
                System.out.println(entry.getKey().getName() + " x " + entry.getValue() + " = $" + (entry.getKey().getPrice() * entry.getValue()));
            }
            calculateTotalPrice();
            System.out.println("Total Price: $" + totalPrice);
        }
    }

    public double getTotalPrice() {
        calculateTotalPrice();
        return totalPrice;
    }
}

class Customer {
    private int customerId;
    private String name;
    private String email;
    private String password;
    private ShoppingCart cart;

    public Customer(int customerId, String name, String email, String password) {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.password = password;
        cart = new ShoppingCart();
    }

    // Registers the customer.
    
    public void register() {
        System.out.println(name + " registered successfully with email: " + email);
    }

    // Logs in the customer.
    
    public void login() {
        System.out.println(name + " logged in successfully.");
    }

    public void viewProducts(Product[] products) {
        System.out.println("Available Products:");
        for(Product product : products) {
            product.getDetails();
        }
    }

 
    public void addToCart(Product product, int quantity) {
        cart.addProduct(product, quantity);
    }

    // Proceeds to checkout.
    public void checkout() {
        System.out.println("Proceeding to checkout...");
        cart.viewCartItems();
        System.out.println("Checkout completed. Total amount paid: $" + cart.getTotalPrice());
    }

    public ShoppingCart getCart() {
        return cart;
    }
}

// main class 
public class ECommerceShoppingCartSystem {
    public static void main(String[] args) {
        // Sample Products
        Product product1 = new Product(101, "Laptop", 800.0, 10);
        Product product2 = new Product(102, "Smartphone", 500.0, 5);
        Product product3 = new Product(103, "Headphones", 50.0, 20);

        Product[] products = {product1, product2, product3};

        // Sample Customer
        Customer customer = new Customer(1, "Shahid", "shahid@example.com", "password123");
        customer.register();
        customer.login();

        // View products
        customer.viewProducts(products);

        // Add products to cart
        customer.addToCart(product1, 1);
        customer.addToCart(product3, 2);

        // View cart items
        customer.getCart().viewCartItems();

        // Checkout
        customer.checkout();
    }
}
