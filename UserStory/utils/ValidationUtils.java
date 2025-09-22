package utils;

import javax.swing.JOptionPane;

/**
 * ValidationUtils class provides input validation methods
 * Handles common validation scenarios and user input sanitization
 */
public class ValidationUtils {
    
    /**
     * Validate and parse a string input for empty/null values
     * @param input The input string to validate
     * @param fieldName The name of the field for error messages
     * @return The trimmed input if valid, null if invalid
     */
    public static String validateStringInput(String input, String fieldName) {
        if (input == null || input.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, 
                fieldName + " cannot be empty!", 
                "Validation Error", 
                JOptionPane.ERROR_MESSAGE);
            return null;
        }
        return input.trim();
    }
    
    /**
     * Validate and parse a double value from string input
     * @param input The input string to parse
     * @param fieldName The name of the field for error messages
     * @return The parsed double value, or -1 if invalid
     */
    public static double validateDoubleInput(String input, String fieldName) {
        try {
            if (input == null || input.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, 
                    fieldName + " cannot be empty!", 
                    "Validation Error", 
                    JOptionPane.ERROR_MESSAGE);
                return -1;
            }
            
            double value = Double.parseDouble(input.trim());
            
            if (value < 0) {
                JOptionPane.showMessageDialog(null, 
                    fieldName + " cannot be negative!", 
                    "Validation Error", 
                    JOptionPane.ERROR_MESSAGE);
                return -1;
            }
            
            return value;
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, 
                "Invalid number format for " + fieldName + "!\nPlease enter a valid number.", 
                "Input Error", 
                JOptionPane.ERROR_MESSAGE);
            return -1;
        }
    }
    
    /**
     * Validate and parse an integer value from string input
     * @param input The input string to parse
     * @param fieldName The name of the field for error messages
     * @return The parsed integer value, or -1 if invalid
     */
    public static int validateIntegerInput(String input, String fieldName) {
        try {
            if (input == null || input.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, 
                    fieldName + " cannot be empty!", 
                    "Validation Error", 
                    JOptionPane.ERROR_MESSAGE);
                return -1;
            }
            
            int value = Integer.parseInt(input.trim());
            
            if (value < 0) {
                JOptionPane.showMessageDialog(null, 
                    fieldName + " cannot be negative!", 
                    "Validation Error", 
                    JOptionPane.ERROR_MESSAGE);
                return -1;
            }
            
            return value;
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, 
                "Invalid number format for " + fieldName + "!\nPlease enter a valid whole number.", 
                "Input Error", 
                JOptionPane.ERROR_MESSAGE);
            return -1;
        }
    }
    
    /**
     * Validate positive integer input (greater than 0)
     * @param input The input string to parse
     * @param fieldName The name of the field for error messages
     * @return The parsed integer value, or -1 if invalid
     */
    public static int validatePositiveIntegerInput(String input, String fieldName) {
        int value = validateIntegerInput(input, fieldName);
        
        if (value == 0) {
            JOptionPane.showMessageDialog(null, 
                fieldName + " must be greater than 0!", 
                "Validation Error", 
                JOptionPane.ERROR_MESSAGE);
            return -1;
        }
        
        return value;
    }
    
    /**
     * Show a confirmation dialog
     * @param message The message to display
     * @param title The title of the dialog
     * @return true if user confirms, false otherwise
     */
    public static boolean showConfirmationDialog(String message, String title) {
        int result = JOptionPane.showConfirmDialog(null, 
            message, 
            title, 
            JOptionPane.YES_NO_OPTION, 
            JOptionPane.QUESTION_MESSAGE);
        return result == JOptionPane.YES_OPTION;
    }
    
    /**
     * Show a success message
     * @param message The success message to display
     */
    public static void showSuccessMessage(String message) {
        JOptionPane.showMessageDialog(null, 
            message, 
            "Success", 
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * Show an error message
     * @param message The error message to display
     */
    public static void showErrorMessage(String message) {
        JOptionPane.showMessageDialog(null, 
            message, 
            "Error", 
            JOptionPane.ERROR_MESSAGE);
    }
    
    /**
     * Show an information message
     * @param message The information message to display
     */
    public static void showInfoMessage(String message) {
        JOptionPane.showMessageDialog(null, 
            message, 
            "Information", 
            JOptionPane.INFORMATION_MESSAGE);
    }
}