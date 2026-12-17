class ShoppingCart {
    String customerName;
    int cartCount = 0;
    static int totalProducts = 0;

    ShoppingCart(String customerName) {
        this.customerName = customerName;
    }

    void addProduct(int quantity) {
        if (quantity <= 0) {
            System.out.println("Invalid quantity");
            return;
        }

        cartCount += quantity;
        totalProducts += quantity;
    }

    void display() {
        System.out.println(customerName + ": " + cartCount + " products");
    }

    static void displayTotal() {
        System.out.println("Total Products: " + totalProducts);
    }
}

public class Shopping {
    public static void main(String[] args) {
        ShoppingCart c1 = new ShoppingCart("aaa");
        ShoppingCart c2 = new ShoppingCart("bbb");
        ShoppingCart c3 = new ShoppingCart("ccc");

        c1.addProduct(3);
        c2.addProduct(5);
        c3.addProduct(2);

        c1.display();
        c2.display();
        c3.display();

        ShoppingCart.displayTotal();
    }
}