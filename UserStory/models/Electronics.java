package models;


public class Electronics extends Product {
    private String brand;
    private int warrantyMonths;
    
    /**
     * Constructor for Electronics
     * @param name The name of the electronic product
     * @param price The price of the electronic product
     * @param brand The brand of the electronic device
     * @param warrantyMonths The warranty period in months
     */
    public Electronics(String name, double price, String brand, int warrantyMonths) {
        super(name, price); // Call parent constructor
        this.brand = brand;
        this.warrantyMonths = warrantyMonths;
    }
    
    /**
     * Simple constructor for basic electronics creation
     * @param name The name of the electronic product
     * @param price The price of the electronic product
     */
    public Electronics(String name, double price) {
        super(name, price);
        this.brand = "Generic";
        this.warrantyMonths = 12; // Default 1 year warranty
    }
    
    // Getters and setters for encapsulation
    public String getBrand() {
        return brand;
    }
    
    public void setBrand(String brand) {
        this.brand = brand;
    }
    
    public int getWarrantyMonths() {
        return warrantyMonths;
    }
    
    public void setWarrantyMonths(int warrantyMonths) {
        this.warrantyMonths = warrantyMonths;
    }
    
    /**
     * Implementation of abstract method from Product
     * Shows polymorphism in action
     * @return Description specific to electronic products
     */
    @Override
    public String getDescription() {
        return "Electronic device: " + getName() + 
               " | Brand: " + brand + 
               " | Warranty: " + warrantyMonths + " months" +
               " | Price: $" + getPrice();
    }
}