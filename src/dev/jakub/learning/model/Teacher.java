package dev.jakub.learning.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Teacher class extends Person class, demonstrating inheritance and polymorphism.
 * 
 * Key concepts demonstrated:
 * - Inheritance from Person class
 * - Method overriding and polymorphism
 * - Static fields and methods
 * - Enums (inner enum for Department)
 * - Collections (ArrayList, List)
 * - Method overloading
 * - Static initialization blocks
 */
public class Teacher extends Person {
    
    /**
     * Enum representing different departments in the school
     * Enums are a special type of class that represents a group of constants
     * This is defined as an inner enum (inside the Teacher class)
     */
    public enum Department {
        COMPUTER_SCIENCE("Computer Science"),
        MATHEMATICS("Mathematics"),
        PHYSICS("Physics"),
        CHEMISTRY("Chemistry"),
        BIOLOGY("Biology"),
        ENGLISH("English"),
        HISTORY("History"),
        ART("Art");
        
        private final String displayName;
        
        // Constructor for enum
        Department(String displayName) {
            this.displayName = displayName;
        }
        
        // Getter for display name
        public String getDisplayName() {
            return displayName;
        }
    }
    
    // Static field - belongs to the class, not individual instances
    // This field is shared among all Teacher objects
    private static int totalTeachers = 0;
    
    // Instance fields specific to Teacher
    private String employeeId;
    private Department department;
    private List<String> subjects;  // Subjects the teacher can teach
    private int yearsOfExperience;
    private double salary;
    private boolean isFullTime;
    
    // Static initialization block - runs when the class is first loaded
    static {
        System.out.println("Teacher class loaded. Initializing static fields...");
        totalTeachers = 0;  // This is redundant since it's already 0, but shows the concept
    }
    
    /**
     * Default constructor for Teacher
     */
    public Teacher() {
        super();
        this.employeeId = "TEMP_" + (++totalTeachers);
        this.department = Department.COMPUTER_SCIENCE;
        this.subjects = new ArrayList<>();
        this.yearsOfExperience = 0;
        this.salary = 0.0;
        this.isFullTime = false;
    }
    
    /**
     * Parameterized constructor for Teacher
     * 
     * @param firstName - teacher's first name
     * @param lastName - teacher's last name
     * @param age - teacher's age
     * @param email - teacher's email
     * @param employeeId - unique employee ID
     * @param department - department the teacher belongs to
     * @param yearsOfExperience - years of teaching experience
     * @param salary - teacher's salary
     * @param isFullTime - whether the teacher is full-time or part-time
     */
    public Teacher(String firstName, String lastName, int age, String email,
                   String employeeId, Department department, int yearsOfExperience,
                   double salary, boolean isFullTime) {
        super(firstName, lastName, age, email);
        
        this.employeeId = employeeId;
        this.department = department;
        this.subjects = new ArrayList<>();
        this.yearsOfExperience = yearsOfExperience;
        this.salary = salary;
        this.isFullTime = isFullTime;
        
        // Increment the static counter
        totalTeachers++;
    }
    
    // Static methods - belong to the class, not individual instances
    
    /**
     * Gets the total number of teachers created
     * This is a static method - it can be called without creating a Teacher object
     * @return the total number of teachers
     */
    public static int getTotalTeachers() {
        return totalTeachers;
    }
    
    /**
     * Resets the teacher counter (useful for testing)
     * This is a static method
     */
    public static void resetTeacherCounter() {
        totalTeachers = 0;
    }
    
    // Getter methods for Teacher-specific fields
    
    public String getEmployeeId() {
        return employeeId;
    }
    
    public Department getDepartment() {
        return department;
    }
    
    public int getYearsOfExperience() {
        return yearsOfExperience;
    }
    
    public double getSalary() {
        return salary;
    }
    
    public boolean isFullTime() {
        return isFullTime;
    }
    
    /**
     * Gets a copy of the subjects list
     * @return a list of subjects the teacher can teach
     */
    public List<String> getSubjects() {
        return new ArrayList<>(subjects);
    }
    
    // Setter methods for Teacher-specific fields
    
    public void setEmployeeId(String employeeId) {
        if (employeeId != null && !employeeId.trim().isEmpty()) {
            this.employeeId = employeeId;
        } else {
            System.out.println("Invalid employee ID provided!");
        }
    }
    
    public void setDepartment(Department department) {
        if (department != null) {
            this.department = department;
        } else {
            System.out.println("Invalid department provided!");
        }
    }
    
    public void setYearsOfExperience(int yearsOfExperience) {
        if (yearsOfExperience >= 0) {
            this.yearsOfExperience = yearsOfExperience;
        } else {
            System.out.println("Invalid years of experience! Must be non-negative.");
        }
    }
    
    public void setSalary(double salary) {
        if (salary >= 0) {
            this.salary = salary;
        } else {
            System.out.println("Invalid salary! Must be non-negative.");
        }
    }
    
    public void setFullTime(boolean fullTime) {
        this.isFullTime = fullTime;
    }
    
    // Methods specific to Teacher class
    
    /**
     * Adds a subject that the teacher can teach
     * @param subject - the subject to add
     */
    public void addSubject(String subject) {
        if (subject != null && !subject.trim().isEmpty()) {
            if (!subjects.contains(subject)) {
                subjects.add(subject);
                System.out.println("Subject '" + subject + "' added successfully!");
            } else {
                System.out.println("Subject '" + subject + "' is already in the list!");
            }
        } else {
            System.out.println("Invalid subject name provided!");
        }
    }
    
    /**
     * Removes a subject from the teacher's list
     * @param subject - the subject to remove
     * @return true if the subject was removed, false if not found
     */
    public boolean removeSubject(String subject) {
        boolean removed = subjects.remove(subject);
        if (removed) {
            System.out.println("Subject '" + subject + "' removed successfully!");
        } else {
            System.out.println("Subject '" + subject + "' not found!");
        }
        return removed;
    }
    
    /**
     * Checks if the teacher can teach a specific subject
     * @param subject - the subject to check
     * @return true if the teacher can teach the subject, false otherwise
     */
    public boolean canTeach(String subject) {
        return subjects.contains(subject);
    }
    
    /**
     * Gets the number of subjects the teacher can teach
     * @return the number of subjects
     */
    public int getSubjectCount() {
        return subjects.size();
    }
    
    /**
     * Gets the teacher's experience level based on years of experience
     * @return the experience level as a string
     */
    public String getExperienceLevel() {
        if (yearsOfExperience < 2) {
            return "Novice";
        } else if (yearsOfExperience < 5) {
            return "Intermediate";
        } else if (yearsOfExperience < 10) {
            return "Experienced";
        } else {
            return "Expert";
        }
    }
    
    /**
     * Calculates the teacher's annual bonus based on experience and performance
     * This demonstrates method overloading - multiple methods with same name but different parameters
     * @return the annual bonus
     */
    public double calculateBonus() {
        // Base bonus calculation
        return salary * 0.1;  // 10% of salary
    }
    
    /**
     * Calculates bonus with performance multiplier
     * @param performanceMultiplier - multiplier based on performance (0.5 - 2.0)
     * @return the calculated bonus
     */
    public double calculateBonus(double performanceMultiplier) {
        if (performanceMultiplier < 0.5 || performanceMultiplier > 2.0) {
            System.out.println("Invalid performance multiplier! Using default calculation.");
            return calculateBonus();
        }
        return salary * 0.1 * performanceMultiplier;
    }
    
    /**
     * Checks if the teacher is eligible for promotion
     * @return true if eligible for promotion, false otherwise
     */
    public boolean isEligibleForPromotion() {
        return yearsOfExperience >= 3 && isFullTime && salary > 0;
    }
    
    /**
     * Override the introduce() method from the parent class
     * This demonstrates polymorphism - same method name, different implementation
     */
    @Override
    public void introduce() {
        // Call the parent class introduce() method
        super.introduce();
        
        // Add Teacher-specific information
        System.out.println("I am a teacher in the " + department.getDisplayName() + " department.");
        System.out.println("My employee ID is: " + employeeId);
        System.out.println("I have " + yearsOfExperience + " years of experience (" + getExperienceLevel() + ").");
        System.out.println("I am a " + (isFullTime ? "full-time" : "part-time") + " teacher.");
        System.out.println("I can teach " + getSubjectCount() + " subjects:");
        
        // Display subjects using enhanced for loop
        for (String subject : subjects) {
            System.out.println("  - " + subject);
        }
        
        if (isEligibleForPromotion()) {
            System.out.println("I am eligible for promotion! 🚀");
        }
    }
    
    /**
     * Displays detailed information about the teacher
     */
    public void displayDetailedInfo() {
        System.out.println("=== TEACHER DETAILS ===");
        System.out.println("Name: " + getFullName());
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Department: " + department.getDisplayName());
        System.out.println("Experience: " + yearsOfExperience + " years (" + getExperienceLevel() + ")");
        System.out.println("Employment Type: " + (isFullTime ? "Full-time" : "Part-time"));
        System.out.println("Salary: $" + String.format("%.2f", salary));
        System.out.println("Annual Bonus: $" + String.format("%.2f", calculateBonus()));
        System.out.println("Subjects: " + subjects);
        System.out.println("=======================");
    }
    
    /**
     * Override toString() method to include Teacher-specific information
     * @return string representation of the Teacher object
     */
    @Override
    public String toString() {
        return "Teacher{" +
                "employeeId='" + employeeId + '\'' +
                ", department=" + department +
                ", subjects=" + subjects +
                ", yearsOfExperience=" + yearsOfExperience +
                ", salary=" + salary +
                ", isFullTime=" + isFullTime +
                "} " + super.toString();
    }
}
