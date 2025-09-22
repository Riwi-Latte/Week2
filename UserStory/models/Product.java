package models;


public abstract class Product {
    private String name;
    private double price;
    
    /**
     * Constructor for Product
     * @param name The name of the product
     * @param price The price of the product
     */
    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public double getPrice() {
        return price;
    }
    
    public void setPrice(double price) {
        this.price = price;
    }
    
    /**
     * Abstract method that must be implemented by subclasses
     * Uses abstraction and polymorphism
     * @return Description of the product
     */
    public abstract String getDescription();
    
    /**
     * Override toString for better object representation
     * @return String representation of the product
     */
    @Override
    public String toString() {
        return "Product: " + name + " - $" + price;
    }
}