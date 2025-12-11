import java.util.ArrayList;

public class Cart {
    private ArrayList<Product> cart;

    public Cart() {
        cart = new ArrayList<>();
    }
    public void addProduct(Product p) {
        cart.add(p);
    }

    public void removeProduct(String name) {
        for (Product p : cart) {
            if (name.equals(p.getName())) {
                cart.remove(p);
                return;
            }
        }
    }

    public double getTotal() {
        double total = 0;
        for (Product p : cart) {
            total += p.getPrice();
        }
        return total;
    }

    public void printCart() {
        int i = 0;
        System.out.println("=== Cart ===");
        for (Product p : cart) {
            i++;
            System.out.printf("%d. %s", i, p.to_String());
        }
    }
}
