package models;


public class Food extends Product {
    private String expirationDate;
    private String category;
    
    /**
     * Constructor for Food
     * @param name The name of the food product
     * @param price The price of the food product
     * @param expirationDate The expiration date of the food
     * @param category The category of food (dairy, meat, vegetables, etc.)
     */
    public Food(String name, double price, String expirationDate, String category) {
        super(name, price); // Call parent constructor
        this.expirationDate = expirationDate;
        this.category = category;
    }
    
    /**
     * Simple constructor for basic food creation
     * @param name The name of the food product
     * @param price The price of the food product
     */
    public Food(String name, double price) {
        super(name, price);
        this.expirationDate = "Not specified";
        this.category = "General";
    }
    
+    public String getExpirationDate() {
        return expirationDate;
    }
    
    public void setExpirationDate(String expirationDate) {
        this.expirationDate = expirationDate;
    }
    
    public String getCategory() {
        return category;
    }
    
    public void setCategory(String category) {
        this.category = category;
    }
    
    /**
     * Implementation of abstract method from Product
     * Shows polymorphism in action
     * @return Description specific to food products
     */
    @Override
    public String getDescription() {
        return "Food item: " + getName() + 
               " | Category: " + category + 
               " | Expires: " + expirationDate + 
               " | Price: $" + getPrice();
    }
}