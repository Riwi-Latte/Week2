package services;

import java.util.ArrayList;
import models.*;

/**
 * InventoryService class contains all business logic for inventory management
 */
public class InventoryService {
    private Inventory inventory;
    
    /**
     * Constructor initializes the inventory
     */
    public InventoryService() {
        this.inventory = new Inventory();
    }
    
    /**
     * Add a product to the inventory
     * @param product The product to add
     * @param stock The initial stock quantity
     * @return true if added successfully, false if product already exists
     */
    public boolean addProduct(Product product, int stock) {
        // Check if product already exists
        if (inventory.getStockMap().containsKey(product.getName())) {
            return false; // Product already exists
        }
        
        // Add product to list and stock to map
        inventory.getProductList().add(product);
        inventory.getStockMap().put(product.getName(), stock);
        
        // Update price array for statistics
        inventory.updatePriceArray();
        
        return true;
    }
    
    /**
     * Get all products in a formatted string for display
     * @return String with all products and their information
     */
    public String listAllProducts() {
        if (inventory.getProductList().isEmpty()) {
            return "No products in inventory.";
        }
        
        StringBuilder result = new StringBuilder();
        result.append("=== INVENTORY LIST ===\n\n");
        
        for (Product product : inventory.getProductList()) {
            int stock = inventory.getStockMap().get(product.getName());
            result.append(product.getDescription()).append("\n");
            result.append("Stock: ").append(stock).append(" units\n");
            result.append("------------------------\n");
        }
        
        return result.toString();
    }
    
    /**
     * Purchase a product (reduce stock and add to purchase history)
     * @param productName The name of the product to purchase
     * @param quantity The quantity to purchase
     * @return Purchase result message
     */
    public String purchaseProduct(String productName, int quantity) {
        // Check if product exists
        if (!inventory.getStockMap().containsKey(productName)) {
            return "Product not found in inventory.";
        }
        
        int currentStock = inventory.getStockMap().get(productName);
        
        // Check if enough stock available
        if (currentStock < quantity) {
            return "Insufficient stock. Available: " + currentStock + " units.";
        }
        
        // Find the product to get price and details
        Product product = null;
        for (Product p : inventory.getProductList()) {
            if (p.getName().equals(productName)) {
                product = p;
                break;
            }
        }
        
        if (product == null) {
            return "Product not found.";
        }
        
        // Calculate total cost
        double totalCost = product.getPrice() * quantity;
        
        // Update stock
        inventory.getStockMap().put(productName, currentStock - quantity);
        
        // Add to purchase history
        String purchaseRecord = quantity + "x " + productName + " - $" + 
                               String.format("%.2f", totalCost);
        inventory.addPurchase(purchaseRecord, totalCost);
        
        return "Purchase successful!\n" +
               "Item: " + productName + "\n" +
               "Quantity: " + quantity + "\n" +
               "Unit Price: $" + String.format("%.2f", product.getPrice()) + "\n" +
               "Total: $" + String.format("%.2f", totalCost) + "\n" +
               "Remaining Stock: " + (currentStock - quantity);
    }
    
    /**
     * Get statistics about the inventory
     * @return String with statistics (most/least expensive products)
     */
    public String getStatistics() {
        if (inventory.getProductList().isEmpty()) {
            return "No products available for statistics.";
        }
        
        Product mostExpensive = inventory.getProductList().get(0);
        Product leastExpensive = inventory.getProductList().get(0);
        double totalValue = 0;
        int totalProducts = 0;
        
        // Find most and least expensive products
        for (Product product : inventory.getProductList()) {
            if (product.getPrice() > mostExpensive.getPrice()) {
                mostExpensive = product;
            }
            if (product.getPrice() < leastExpensive.getPrice()) {
                leastExpensive = product;
            }
            
            // Calculate total inventory value
            int stock = inventory.getStockMap().get(product.getName());
            totalValue += product.getPrice() * stock;
            totalProducts += stock;
        }
        
        double averagePrice = totalValue / totalProducts;
        
        StringBuilder stats = new StringBuilder();
        stats.append("=== INVENTORY STATISTICS ===\n\n");
        stats.append("Most Expensive Product:\n");
        stats.append(mostExpensive.getDescription()).append("\n\n");
        stats.append("Least Expensive Product:\n");
        stats.append(leastExpensive.getDescription()).append("\n\n");
        stats.append("Total Products: ").append(inventory.getProductList().size()).append("\n");
        stats.append("Total Stock Units: ").append(totalProducts).append("\n");
        stats.append("Total Inventory Value: $").append(String.format("%.2f", totalValue)).append("\n");
        stats.append("Average Price per Unit: $").append(String.format("%.2f", averagePrice)).append("\n");
        
        return stats.toString();
    }
    
    /**
     * Search for products by name (partial matches allowed)
     * @param searchTerm The term to search for
     * @return String with search results
     */
    public String searchProducts(String searchTerm) {
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            return "Please enter a search term.";
        }
        
        ArrayList<Product> matchingProducts = new ArrayList<>();
        String lowerSearchTerm = searchTerm.toLowerCase();
        
        // Find products with partial name matches
        for (Product product : inventory.getProductList()) {
            if (product.getName().toLowerCase().contains(lowerSearchTerm)) {
                matchingProducts.add(product);
            }
        }
        
        if (matchingProducts.isEmpty()) {
            return "No products found matching: " + searchTerm;
        }
        
        StringBuilder result = new StringBuilder();
        result.append("=== SEARCH RESULTS ===\n");
        result.append("Found ").append(matchingProducts.size()).append(" product(s) matching '").append(searchTerm).append("':\n\n");
        
        for (Product product : matchingProducts) {
            int stock = inventory.getStockMap().get(product.getName());
            result.append(product.getDescription()).append("\n");
            result.append("Stock: ").append(stock).append(" units\n");
            result.append("------------------------\n");
        }
        
        return result.toString();
    }
    
    /**
     * Get the final purchase receipt
     * @return String with complete purchase history and total
     */
    public String getFinalReceipt() {
        if (inventory.getPurchaseHistory().isEmpty()) {
            return "No purchases made during this session.";
        }
        
        StringBuilder receipt = new StringBuilder();
        receipt.append("=== FINAL PURCHASE RECEIPT ===\n\n");
        
        for (String purchase : inventory.getPurchaseHistory()) {
            receipt.append(purchase).append("\n");
        }
        
        receipt.append("\n------------------------\n");
        receipt.append("TOTAL PURCHASES: $").append(String.format("%.2f", inventory.getTotalPurchases()));
        receipt.append("\n\nThank you for your business!");
        
        return receipt.toString();
    }
    
    /**
     * Get all product names for selection lists
     * @return Array of product names
     */
    public String[] getProductNames() {
        String[] names = new String[inventory.getProductList().size()];
        for (int i = 0; i < inventory.getProductList().size(); i++) {
            names[i] = inventory.getProductList().get(i).getName();
        }
        return names;
    }
    
    /**
     * Check if inventory has products
     * @return true if inventory has products, false otherwise
     */
    public boolean hasProducts() {
        return !inventory.getProductList().isEmpty();
    }
}