
import java.util.ArrayList;
import java.util.HashMap;

//This class will manage the list of the products
public class Inventory {
    private ArrayList<Product> products = new ArrayList<>();
    private HashMap<String, Integer> stock = new HashMap<>();

    public ArrayList<Product> getProducts() {
        return products;
    }

    public HashMap<String, Integer> getStock() {
        return stock;
    }

    public void addProduct(Product p, int quantity) {
        products.add(p);
        stock.put(p.getName(), quantity);
    }
}
