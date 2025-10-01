package dev.jakub.learning.utils;

import java.util.Scanner;

/**
 * InputHelper class provides utility methods for user input handling.
 * This class demonstrates:
 * - Static utility methods
 * - Input validation
 * - Scanner usage
 * - Exception handling concepts
 * - Method overloading
 * - String manipulation
 */
public class InputHelper {
    
    // Static Scanner object - shared across all methods
    // This is more efficient than creating a new Scanner each time
    private static Scanner scanner = new Scanner(System.in);
    
    /**
     * Private constructor to prevent instantiation
     * Since this is a utility class with only static methods,
     * we don't want anyone to create instances of it
     */
    private InputHelper() {
        // This constructor is intentionally empty
        // It prevents instantiation of the utility class
    }
    
    /**
     * Gets a string input from the user
     * @param prompt - the message to display to the user
     * @return the string input from the user
     */
    public static String getStringInput(String prompt) {
        System.out.print(prompt + ": ");
        try {
            if (!scanner.hasNextLine()) {
                System.out.println("No input available, using default value: 'default'");
                return "default";
            }
            return scanner.nextLine().trim();
        } catch (Exception e) {
            System.out.println("Input error, using default value: 'default'");
            return "default";
        }
    }
    
    /**
     * Gets a string input with validation
     * @param prompt - the message to display to the user
     * @param allowEmpty - whether empty input is allowed
     * @return the validated string input
     */
    public static String getStringInput(String prompt, boolean allowEmpty) {
        String input;
        do {
            input = getStringInput(prompt);
            if (!allowEmpty && input.isEmpty()) {
                System.out.println("Input cannot be empty! Please try again.");
            }
        } while (!allowEmpty && input.isEmpty());
        
        return input;
    }
    
    /**
     * Gets an integer input from the user
     * @param prompt - the message to display to the user
     * @return the integer input from the user
     */
    public static int getIntInput(String prompt) {
        int value = 0;
        boolean validInput = false;
        
        while (!validInput) {
            try {
                System.out.print(prompt + ": ");
                if (!scanner.hasNextLine()) {
                    System.out.println("No input available, using default value: 0");
                    return 0;
                }
                String input = scanner.nextLine().trim();
                value = Integer.parseInt(input);
                validInput = true;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid integer.");
            } catch (Exception e) {
                System.out.println("Input error, using default value: 0");
                return 0;
            }
        }
        
        return value;
    }
    
    /**
     * Gets an integer input with range validation
     * @param prompt - the message to display to the user
     * @param min - minimum allowed value
     * @param max - maximum allowed value
     * @return the validated integer input
     */
    public static int getIntInput(String prompt, int min, int max) {
        int value = 0; // Initialize with default value
        boolean validInput = false;
        
        while (!validInput) {
            try {
                System.out.print(prompt + " (" + min + "-" + max + "): ");
                if (!scanner.hasNextLine()) {
                    // If no input is available, return a default value
                    System.out.println("No input available, using default value: " + min);
                    return min;
                }
                String input = scanner.nextLine().trim();
                value = Integer.parseInt(input);
                
                if (value >= min && value <= max) {
                    validInput = true;
                } else {
                    System.out.println("Input must be between " + min + " and " + max + "!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid integer.");
            } catch (Exception e) {
                // Handle any other exceptions (like NoSuchElementException)
                System.out.println("Input error, using default value: " + min);
                return min;
            }
        }
        
        return value;
    }
    
    /**
     * Gets a double input from the user
     * @param prompt - the message to display to the user
     * @return the double input from the user
     */
    public static double getDoubleInput(String prompt) {
        double value = 0.0;
        boolean validInput = false;
        
        while (!validInput) {
            try {
                System.out.print(prompt + ": ");
                String input = scanner.nextLine().trim();
                value = Double.parseDouble(input);
                validInput = true;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            }
        }
        
        return value;
    }
    
    /**
     * Gets a double input with range validation
     * @param prompt - the message to display to the user
     * @param min - minimum allowed value
     * @param max - maximum allowed value
     * @return the validated double input
     */
    public static double getDoubleInput(String prompt, double min, double max) {
        double value = 0.0; // Initialize with default value
        boolean validInput = false;
        
        while (!validInput) {
            try {
                System.out.print(prompt + " (" + min + "-" + max + "): ");
                String input = scanner.nextLine().trim();
                value = Double.parseDouble(input);
                
                if (value >= min && value <= max) {
                    validInput = true;
                } else {
                    System.out.println("Input must be between " + min + " and " + max + "!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            }
        }
        
        return value;
    }
    
    /**
     * Gets a boolean input from the user (yes/no)
     * @param prompt - the message to display to the user
     * @return true if user enters yes/y, false if user enters no/n
     */
    public static boolean getBooleanInput(String prompt) {
        String input;
        boolean validInput = false;
        
        while (!validInput) {
            input = getStringInput(prompt + " (yes/no)");
            String lowerInput = input.toLowerCase();
            
            if (lowerInput.equals("yes") || lowerInput.equals("y")) {
                return true;
            } else if (lowerInput.equals("no") || lowerInput.equals("n")) {
                return false;
            } else {
                System.out.println("Please enter 'yes' or 'no'.");
            }
        }
        
        return false; // This line should never be reached
    }
    
    /**
     * Gets a choice from a menu
     * @param prompt - the message to display to the user
     * @param options - array of menu options
     * @return the selected option index (0-based)
     */
    public static int getMenuChoice(String prompt, String[] options) {
        System.out.println(prompt);
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }
        
        return getIntInput("Enter your choice", 1, options.length) - 1;
    }
    
    /**
     * Pauses the program until user presses Enter
     * @param message - optional message to display
     */
    public static void pause(String message) {
        if (message != null && !message.isEmpty()) {
            System.out.println(message);
        }
        System.out.print("Press Enter to continue...");
        scanner.nextLine();
    }
    
    /**
     * Pauses the program until user presses Enter (no message)
     */
    public static void pause() {
        pause("");
    }
    
    /**
     * Clears the console screen
     * Note: This is a simple implementation and may not work on all systems
     */
    public static void clearScreen() {
        // Print multiple newlines to simulate clearing the screen
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }
    
    /**
     * Validates an email address format
     * @param email - the email to validate
     * @return true if email format is valid, false otherwise
     */
    public static boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        
        // Simple email validation
        return email.contains("@") && 
               email.contains(".") && 
               email.indexOf("@") > 0 && 
               email.lastIndexOf(".") > email.indexOf("@") + 1;
    }
    
    /**
     * Validates a name (first name or last name)
     * @param name - the name to validate
     * @return true if name is valid, false otherwise
     */
    public static boolean isValidName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }
        
        // Check if name contains only letters, spaces, and common name characters
        String trimmedName = name.trim();
        return trimmedName.matches("[a-zA-Z\\s\\-']+") && trimmedName.length() >= 2;
    }
    
    /**
     * Formats a name (capitalizes first letter of each word)
     * @param name - the name to format
     * @return the formatted name
     */
    public static String formatName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return name;
        }
        
        String[] words = name.trim().toLowerCase().split("\\s+");
        StringBuilder formatted = new StringBuilder();
        
        for (int i = 0; i < words.length; i++) {
            if (i > 0) {
                formatted.append(" ");
            }
            if (!words[i].isEmpty()) {
                formatted.append(Character.toUpperCase(words[i].charAt(0)))
                        .append(words[i].substring(1));
            }
        }
        
        return formatted.toString();
    }
    
    /**
     * Closes the scanner
     * This should be called when the program is finished
     */
    public static void closeScanner() {
        if (scanner != null) {
            scanner.close();
        }
    }
}
