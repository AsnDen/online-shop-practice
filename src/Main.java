public class Main {
    public static void main(String[] args) {
        Cart cart = new Cart();

        Product p1 = new Product("Notebook", 100.3);
        Product p2 = new Product("Pen", 14);
        Product p3 = new Product("Book", 0.8);

        cart.addProduct(p1);
        cart.addProduct(p2);
        cart.addProduct(p3);

        cart.printCart();
        cart.removeProduct("Pen");
        cart.printCart();
    }
}