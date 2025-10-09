
// Subclass Food that inherits of Product
public class Food extends Product {
    public Food(String name, double price) {
        super(name, price);
    }

    @Override
    public String getDescription() {
        return "Food: " + getName();
    }
}
