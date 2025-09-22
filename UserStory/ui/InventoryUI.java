package ui;

import javax.swing.JOptionPane;
import models.*;
import services.InventoryService;
import utils.ValidationUtils;

/**
 * InventoryUI class handles all user interface interactions using JOptionPane
 */
public class InventoryUI {
    private InventoryService inventoryService;
    private boolean running;
    
    /**
     * Constructor initializes the inventory service
     */
    public InventoryUI() {
        this.inventoryService = new InventoryService();
        this.running = true;
    }
    
    /**
     * Start the main application loop
     */
    public void start() {
        // Welcome message
        JOptionPane.showMessageDialog(null, 
            "Welcome to Inventory Management System!", 
            "Welcome", 
            JOptionPane.INFORMATION_MESSAGE);
        
        // Main menu loop
        while (running) {
            showMainMenu();
        }
        
        // Show final receipt when exiting
        showFinalReceipt();
    }
    
    /**
     * Display the main menu and handle user selection
     */
    private void showMainMenu() {
        String[] options = {
            "Add Product",
            "List Inventory", 
            "Purchase Product",
            "View Statistics",
            "Search Product",
            "Exit"
        };
        
        String choice = (String) JOptionPane.showInputDialog(null,
            "Select an option:",
            "Inventory Management System - Main Menu",
            JOptionPane.QUESTION_MESSAGE,
            null,
            options,
            options[0]);
        
        if (choice == null) {
            // User clicked cancel or closed dialog
            exitApplication();
            return;
        }
        
        switch (choice) {
            case "Add Product":
                addProductMenu();
                break;
            case "List Inventory":
                listInventory();
                break;
            case "Purchase Product":
                purchaseProductMenu();
                break;
            case "View Statistics":
                viewStatistics();
                break;
            case "Search Product":
                searchProductMenu();
                break;
            case "Exit":
                exitApplication();
                break;
        }
    }
    
    /**
     * Handle adding a new product to inventory
     */
    private void addProductMenu() {
        // Select product type
        String[] productTypes = {"Food", "Electronics"};
        String selectedType = (String) JOptionPane.showInputDialog(null,
            "Select product type:",
            "Add Product - Select Type",
            JOptionPane.QUESTION_MESSAGE,
            null,
            productTypes,
            productTypes[0]);
        
        if (selectedType == null) return; // User cancelled
        
        // Get product name
        String name = JOptionPane.showInputDialog(null, 
            "Enter product name:", 
            "Add Product - Name", 
            JOptionPane.QUESTION_MESSAGE);
        
        name = ValidationUtils.validateStringInput(name, "Product name");
        if (name == null) return;
        
        // Get product price
        String priceStr = JOptionPane.showInputDialog(null, 
            "Enter product price:", 
            "Add Product - Price", 
            JOptionPane.QUESTION_MESSAGE);
        
        double price = ValidationUtils.validateDoubleInput(priceStr, "Price");
        if (price == -1) return;
        
        // Get initial stock
        String stockStr = JOptionPane.showInputDialog(null, 
            "Enter initial stock quantity:", 
            "Add Product - Stock", 
            JOptionPane.QUESTION_MESSAGE);
        
        int stock = ValidationUtils.validatePositiveIntegerInput(stockStr, "Stock quantity");
        if (stock == -1) return;
        
        // Create product based on type
        Product product;
        if (selectedType.equals("Food")) {
            product = createFoodProduct(name, price);
        } else {
            product = createElectronicsProduct(name, price);
        }
        
        if (product == null) return; // User cancelled during creation
        
        // Add product to inventory
        boolean success = inventoryService.addProduct(product, stock);
        
        if (success) {
            ValidationUtils.showSuccessMessage(
                "Product added successfully!\n\n" + 
                product.getDescription() + "\n" +
                "Initial Stock: " + stock + " units");
        } else {
            ValidationUtils.showErrorMessage(
                "Product '" + name + "' already exists in inventory!");
        }
    }
    
    /**
     * Create a food product with additional details
     */
    private Product createFoodProduct(String name, double price) {
        // Get expiration date
        String expirationDate = JOptionPane.showInputDialog(null, 
            "Enter expiration date (optional):", 
            "Add Food - Expiration Date", 
            JOptionPane.QUESTION_MESSAGE);
        
        // Get food category
        String category = JOptionPane.showInputDialog(null, 
            "Enter food category (dairy, meat, vegetables, etc.):", 
            "Add Food - Category", 
            JOptionPane.QUESTION_MESSAGE);
        
        if (expirationDate != null && !expirationDate.trim().isEmpty() &&
            category != null && !category.trim().isEmpty()) {
            return new Food(name, price, expirationDate.trim(), category.trim());
        } else {
            return new Food(name, price); // Use simple constructor
        }
    }
    
    /**
     * Create an electronics product with additional details
     */
    private Product createElectronicsProduct(String name, double price) {
        // Get brand
        String brand = JOptionPane.showInputDialog(null, 
            "Enter brand name (optional):", 
            "Add Electronics - Brand", 
            JOptionPane.QUESTION_MESSAGE);
        
        // Get warranty months
        String warrantyStr = JOptionPane.showInputDialog(null, 
            "Enter warranty period in months (optional):", 
            "Add Electronics - Warranty", 
            JOptionPane.QUESTION_MESSAGE);
        
        if (brand != null && !brand.trim().isEmpty() && 
            warrantyStr != null && !warrantyStr.trim().isEmpty()) {
            
            int warranty = ValidationUtils.validateIntegerInput(warrantyStr, "Warranty months");
            if (warranty == -1) {
                return new Electronics(name, price); // Use simple constructor if validation fails
            }
            return new Electronics(name, price, brand.trim(), warranty);
        } else {
            return new Electronics(name, price); // Use simple constructor
        }
    }
    
    /**
     * Display all products in inventory
     */
    private void listInventory() {
        String inventoryList = inventoryService.listAllProducts();
        
        JOptionPane.showMessageDialog(null, 
            inventoryList, 
            "Inventory List", 
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * Handle product purchase
     */
    private void purchaseProductMenu() {
        if (!inventoryService.hasProducts()) {
            ValidationUtils.showErrorMessage("No products available for purchase!");
            return;
        }
        
        // Get available product names
        String[] productNames = inventoryService.getProductNames();
        
        // Let user select product
        String selectedProduct = (String) JOptionPane.showInputDialog(null,
            "Select product to purchase:",
            "Purchase Product - Select Item",
            JOptionPane.QUESTION_MESSAGE,
            null,
            productNames,
            productNames[0]);
        
        if (selectedProduct == null) return; // User cancelled
        
        // Get quantity to purchase
        String quantityStr = JOptionPane.showInputDialog(null, 
            "Enter quantity to purchase:", 
            "Purchase Product - Quantity", 
            JOptionPane.QUESTION_MESSAGE);
        
        int quantity = ValidationUtils.validatePositiveIntegerInput(quantityStr, "Quantity");
        if (quantity == -1) return;
        
        // Process purchase
        String result = inventoryService.purchaseProduct(selectedProduct, quantity);
        
        if (result.startsWith("Purchase successful")) {
            ValidationUtils.showSuccessMessage(result);
        } else {
            ValidationUtils.showErrorMessage(result);
        }
    }
    
    /**
     * Display inventory statistics
     */
    private void viewStatistics() {
        String statistics = inventoryService.getStatistics();
        
        JOptionPane.showMessageDialog(null, 
            statistics, 
            "Inventory Statistics", 
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * Handle product search
     */
    private void searchProductMenu() {
        String searchTerm = JOptionPane.showInputDialog(null, 
            "Enter product name to search for:", 
            "Search Product", 
            JOptionPane.QUESTION_MESSAGE);
        
        searchTerm = ValidationUtils.validateStringInput(searchTerm, "Search term");
        if (searchTerm == null) return;
        
        String searchResults = inventoryService.searchProducts(searchTerm);
        
        JOptionPane.showMessageDialog(null, 
            searchResults, 
            "Search Results", 
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * Handle application exit
     */
    private void exitApplication() {
        boolean confirmed = ValidationUtils.showConfirmationDialog(
            "Are you sure you want to exit the application?", 
            "Confirm Exit");
        
        if (confirmed) {
            running = false;
        }
    }
    
    /**
     * Show final purchase receipt when exiting
     */
    private void showFinalReceipt() {
        String receipt = inventoryService.getFinalReceipt();
        
        JOptionPane.showMessageDialog(null, 
            receipt, 
            "Final Receipt", 
            JOptionPane.INFORMATION_MESSAGE);
        
        ValidationUtils.showInfoMessage("Thank you for using the Inventory Management System!\nGoodbye!");
    }
}