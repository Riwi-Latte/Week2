package models;

import java.util.ArrayList;
import java.util.HashMap;


public class Inventory {
    private ArrayList<Product> productList;           // List of products
    private HashMap<String, Integer> stockMap;        // Stock by product name
    private double[] priceArray;                      // Optional for quick statistics
    private ArrayList<String> purchaseHistory;        // Track purchases for receipt
    private double totalPurchases;                    // Total amount of purchases
    

    public Inventory() {
        this.productList = new ArrayList<>();
        this.stockMap = new HashMap<>();
        this.priceArray = new double[100]; // Initial capacity
        this.purchaseHistory = new ArrayList<>();
        this.totalPurchases = 0.0;
    }
    
    public ArrayList<Product> getProductList() {
        return productList;
    }
    
    public HashMap<String, Integer> getStockMap() {
        return stockMap;
    }
    
    public double[] getPriceArray() {
        return priceArray;
    }
    
    public ArrayList<String> getPurchaseHistory() {
        return purchaseHistory;
    }
    
    public double getTotalPurchases() {
        return totalPurchases;
    }
    
    public void setTotalPurchases(double totalPurchases) {
        this.totalPurchases = totalPurchases;
    }
    
    /**
     * Add a purchase to the history
     * @param purchase The purchase description
     * @param amount The amount of the purchase
     */
    public void addPurchase(String purchase, double amount) {
        purchaseHistory.add(purchase);
        totalPurchases += amount;
    }
    
    /**
     * Clear the purchase history (for new sessions)
     */
    public void clearPurchaseHistory() {
        purchaseHistory.clear();
        totalPurchases = 0.0;
    }
    
    /**
     * Update price array for quick statistics
     * This method synchronizes the price array with the product list
     */
    public void updatePriceArray() {
        // Resize array if needed
        if (productList.size() > priceArray.length) {
            priceArray = new double[productList.size() * 2];
        }
        
        // Copy prices to array
        for (int i = 0; i < productList.size(); i++) {
            priceArray[i] = productList.get(i).getPrice();
        }
    }
}