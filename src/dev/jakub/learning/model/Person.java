package dev.jakub.learning.model;

/**
 * Person class represents a basic person with common properties.
 * This class demonstrates:
 * - Class definition and encapsulation
 * - Private fields with getters and setters
 * - Constructors (default and parameterized)
 * - Method overloading
 * - toString() method override
 * - Access modifiers (private, public)
 */
public class Person {
    
    // Private fields - these can only be accessed within this class
    // This is called "encapsulation" - hiding internal data
    private String firstName;
    private String lastName;
    private int age;
    private String email;
    
    /**
     * Default constructor - creates a Person with no initial values
     * This is useful when you want to set values later using setters
     */
    public Person() {
        // Initialize with default values
        this.firstName = "Unknown";
        this.lastName = "Unknown";
        this.age = 0;
        this.email = "unknown@example.com";
    }
    
    /**
     * Parameterized constructor - creates a Person with initial values
     * This is more convenient when you know the values at creation time
     * 
     * @param firstName - the person's first name
     * @param lastName - the person's last name
     * @param age - the person's age
     * @param email - the person's email address
     */
    public Person(String firstName, String lastName, int age, String email) {
        // Use 'this' keyword to refer to the current object's fields
        // This helps distinguish between parameter names and field names
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.email = email;
    }
    
    /**
     * Another constructor with fewer parameters
     * This demonstrates constructor overloading - multiple constructors with different parameters
     * 
     * @param firstName - the person's first name
     * @param lastName - the person's last name
     */
    public Person(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = 0;  // Default age
        this.email = firstName.toLowerCase() + "." + lastName.toLowerCase() + "@example.com";
    }
    
    // Getter methods - provide read access to private fields
    // This follows the "encapsulation" principle
    
    /**
     * Gets the person's first name
     * @return the first name
     */
    public String getFirstName() {
        return firstName;
    }
    
    /**
     * Gets the person's last name
     * @return the last name
     */
    public String getLastName() {
        return lastName;
    }
    
    /**
     * Gets the person's age
     * @return the age
     */
    public int getAge() {
        return age;
    }
    
    /**
     * Gets the person's email
     * @return the email
     */
    public String getEmail() {
        return email;
    }
    
    // Setter methods - provide write access to private fields
    
    /**
     * Sets the person's first name
     * @param firstName - the new first name
     */
    public void setFirstName(String firstName) {
        // Add validation to ensure data integrity
        if (firstName != null && !firstName.trim().isEmpty()) {
            this.firstName = firstName;
        } else {
            System.out.println("Invalid first name provided!");
        }
    }
    
    /**
     * Sets the person's last name
     * @param lastName - the new last name
     */
    public void setLastName(String lastName) {
        if (lastName != null && !lastName.trim().isEmpty()) {
            this.lastName = lastName;
        } else {
            System.out.println("Invalid last name provided!");
        }
    }
    
    /**
     * Sets the person's age
     * @param age - the new age
     */
    public void setAge(int age) {
        // Add validation to ensure age is reasonable
        if (age >= 0 && age <= 150) {
            this.age = age;
        } else {
            System.out.println("Invalid age provided! Age must be between 0 and 150.");
        }
    }
    
    /**
     * Sets the person's email
     * @param email - the new email
     */
    public void setEmail(String email) {
        // Simple email validation
        if (email != null && email.contains("@") && email.contains(".")) {
            this.email = email;
        } else {
            System.out.println("Invalid email format provided!");
        }
    }
    
    /**
     * Gets the person's full name
     * This is a computed property - it combines two fields
     * @return the full name (first name + last name)
     */
    public String getFullName() {
        return firstName + " " + lastName;
    }
    
    /**
     * Checks if the person is an adult (18 or older)
     * This demonstrates a method that returns a boolean
     * @return true if the person is 18 or older, false otherwise
     */
    public boolean isAdult() {
        return age >= 18;
    }
    
    /**
     * Introduces the person by printing their information
     * This demonstrates a method that performs an action (side effect)
     */
    public void introduce() {
        System.out.println("Hello! My name is " + getFullName() + 
                          ", I am " + age + " years old, and my email is " + email);
    }
    
    /**
     * Override the toString() method from Object class
     * This method is automatically called when the object is converted to String
     * (e.g., when printing the object or concatenating with a string)
     * 
     * @return a string representation of the Person object
     */
    @Override
    public String toString() {
        return "Person{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", age=" + age +
                ", email='" + email + '\'' +
                '}';
    }
    
    /**
     * Override the equals() method to compare Person objects
     * This is important for collections and comparisons
     * 
     * @param obj - the object to compare with
     * @return true if the objects are equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        // Check if the object is the same reference
        if (this == obj) return true;
        
        // Check if the object is null or not the same class
        if (obj == null || getClass() != obj.getClass()) return false;
        
        // Cast the object to Person and compare fields
        Person person = (Person) obj;
        return age == person.age &&
               firstName.equals(person.firstName) &&
               lastName.equals(person.lastName) &&
               email.equals(person.email);
    }
}
