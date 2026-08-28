import java.util.*;

class Product {
    int id; String name; double price; int stock;
    Product(int id, String name, double price, int stock) {
        this.id = id; this.name = name; this.price = price; this.stock = stock;
    }
}

class Customer {
    int id; String name; Cart cart = new Cart();
    Customer(int id, String name) { this.id = id; this.name = name; }
}

class Cart {
    Map<Product, Integer> items = new HashMap<>();
    void add(Product p, int qty) {
        if (p.stock >= qty) items.put(p, items.getOrDefault(p, 0) + qty);
    }
    double subtotal() {
        double s = 0;
        for (Map.Entry<Product,Integer> e : items.entrySet())
            s += e.getKey().price * e.getValue();
        return s;
    }
}

interface PaymentMethod { boolean pay(double amt); }

class UPIPayment implements PaymentMethod {
    String id; UPIPayment(String id) { this.id = id; }
    public boolean pay(double amt) { return true; }
}

class CardPayment implements PaymentMethod {
    public boolean pay(double amt) { return true; }
}

class Order {
    int id; Customer c; Map<Product,Integer> items; double total; String status;
    Order(int id, Customer c, Map<Product,Integer> items, double total) {
        this.id = id; this.c = c; this.items = items; this.total = total; this.status = "CONFIRMED";
    }
    void display() {
        System.out.println("===== ORDER SUMMARY =====");
        System.out.println("Order ID: " + id);
        System.out.println("Customer: " + c.name);
        System.out.println("Products:");
        for (Map.Entry<Product,Integer> e : items.entrySet())
            System.out.printf("%s x%d    ₹%.2f\n", e.getKey().name, e.getValue(), e.getKey().price * e.getValue());
        System.out.printf("Subtotal: ₹%.2f\n", total);
        System.out.printf("Total: ₹%.2f\n", total);
        System.out.println("Order Status: " + status);
        System.out.println("=========================");
    }
}

public class ECommerceSystem {
    public static void main(String[] args) {
        Product p1 = new Product(101, "Laptop", 60000, 5);
        Product p2 = new Product(102, "Mouse", 1500, 10);
        Customer c = new Customer(501, "Rahul");
        c.cart.add(p1, 1);
        c.cart.add(p2, 2);
        double total = c.cart.subtotal();
        PaymentMethod pm = new UPIPayment("rahul@upi");
        if (pm.pay(total)) {
            Order o = new Order(1001, c, c.cart.items, total);
            o.display();
        }
    }
}
