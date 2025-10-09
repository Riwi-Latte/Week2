
import javax.swing.JOptionPane;

public class MiniShop {

    //Method for the menu
    public static void main(String[] args) {
        Inventory inventory = new Inventory();
        boolean exit = false;

        while (!exit) {
            String option = JOptionPane.showInputDialog(
                    "MiniShop\n" +
                    "1. Add product\n" +
                    "2. List inventory\n" +
                    "3. Buy product\n" +
                    "4. Statistics\n" +
                    "5. Search product" +
                    "6. Exit\n\n" +
                    "Choose an option:");

            if (option == null) break;

            try {
                switch (option) {
                    case "1":
                        addProduct(inventory);
                        break;
                    case "2":
                        listInventory(inventory);
                        break;
                    case "3":
                        buyProduct(inventory);
                        break;
                    case "4":
                        statistics(inventory);
                        break;
                    case "5":
                        searchProduct(inventory);
                        break;
                    case "6":
                        exit = true;
                        JOptionPane.showMessageDialog(null, "Thank you for use MiniShop");
                        break;
                    default:
                        JOptionPane.showMessageDialog(null, "Option not valid");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "You must enter a valid option.");
            }
        }
    }

    //Method for add product
    private static void addProduct(Inventory inventory) {
        String type = JOptionPane.showInputDialog("Product type (1=Food, 2=Appliance):");
        String name = JOptionPane.showInputDialog("Name of product:");
        double price = Double.parseDouble(JOptionPane.showInputDialog("Price:"));
        int quantity = Integer.parseInt(JOptionPane.showInputDialog("Quantity on stock:"));

        if (inventory.getStock().containsKey(name)) {
            JOptionPane.showMessageDialog(null, "This product already exists.");
            return;
        }

        Product p;
        if (type.equals("1")) {
            p = new Food(name, price);
        } else {
            p = new Appliance(name, price);
        }

        inventory.addProduct(p, quantity);
        JOptionPane.showMessageDialog(null, "Product added successfully.");
    }

    //Method for show the list inventory
    private static void listInventory(Inventory inventory) {
        String text = "Inventory:\n";
        for (Product p : inventory.getProducts()) {
            text = text + p.getDescription()
                    + " - Price: " + p.getPrice()
                    + " - Stock: " + inventory.getStock().get(p.getName())
                    + "\n";
        }
        JOptionPane.showMessageDialog(null, text);
    }

    //Method for buy a product
    private static void buyProduct(Inventory inventory) {
        String name = JOptionPane.showInputDialog("Name of product to buy:");
        int quantity = Integer.parseInt(JOptionPane.showInputDialog("Quantity:"));

        if (!inventory.getStock().containsKey(name)) {
            JOptionPane.showMessageDialog(null, "Product not found.");
            return;
        }

        int currentStock = inventory.getStock().get(name);
        if (quantity > currentStock) {
            JOptionPane.showMessageDialog(null, "There is not enough stock.");
            return;
        }

        inventory.getStock().put(name, currentStock - quantity);
        JOptionPane.showMessageDialog(null, "Purchase successfully. Thank you");
    }

    //Method for show statistics
    private static void statistics(Inventory inventory) {
        if (inventory.getProducts().isEmpty()) {
            JOptionPane.showMessageDialog(null, "There are no products.");
            return;
        }

        Product moreExpensive = inventory.getProducts().get(0);
        Product cheaper = inventory.getProducts().get(0);

        for (Product p : inventory.getProducts()) {
            if (p.getPrice() > moreExpensive.getPrice()) moreExpensive = p;
            if (p.getPrice() < cheaper.getPrice()) cheaper = p;
        }

        JOptionPane.showMessageDialog(null,
            "More expensive: " + moreExpensive.getDescription() + " $" + moreExpensive.getPrice() +
            "\nMore affordable: " + cheaper.getDescription() + " $" + cheaper.getPrice()
        );
    }

    private static void searchProduct(Inventory inventory) {
        String text = "Inventory:\n";
        for (Product p : inventory.getProducts()) {
            text = text + p.getDescription()
                    + " - Price: " + p.getPrice()
                    + " - Stock: " + inventory.getStock().get(p.getName())
                    + "\n";
        }
        JOptionPane.showMessageDialog(null, text);
    }
}
