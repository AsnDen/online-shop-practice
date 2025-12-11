import java.util.PrimitiveIterator;

public class Product {
    private String name;
    private double price;

    public Product(String n, double p) {
        if (p < 0) {
            throw new RuntimeException("Price can't be negative");
        }
        this.name = n;
        this.price = p;

    }
    public String getName() {
        return this.name;
    }
    public double getPrice() {
        return  this.price;
    }
    public String to_String() {
        return "%s - %f rub\n".formatted(this.name, this.price);
    }
}
