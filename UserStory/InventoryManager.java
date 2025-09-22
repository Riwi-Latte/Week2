import ui.InventoryUI;

/**
 * InventoryManager - Main entry point for the Inventory Management System
 */
public class InventoryManager {
    
    /**
     * Main method - Application entry point
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        try {
            // Create and start the user interface
            InventoryUI ui = new InventoryUI();
            ui.start();
            
        } catch (Exception e) {
            // Handle any unexpected errors gracefully
            System.err.println("An unexpected error occurred. Please restart the application.");
        }
    }
}