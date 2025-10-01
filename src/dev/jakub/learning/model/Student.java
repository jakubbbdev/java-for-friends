package dev.jakub.learning.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Student class extends Person class, demonstrating inheritance in Java.
 * 
 * Key concepts demonstrated:
 * - Inheritance (extends keyword)
 * - Method overriding (@Override annotation)
 * - Super keyword (calling parent class methods/constructors)
 * - Additional fields and methods specific to Student
 * - Collections (ArrayList, List)
 * - Enhanced for loops
 * - String manipulation
 */
public class Student extends Person {
    
    // Additional fields specific to Student
    private String studentId;
    private String major;
    private int yearOfStudy;  // 1 = freshman, 2 = sophomore, etc.
    private List<String> courses;  // List of courses the student is taking
    private double gpa;  // Grade Point Average
    
    /**
     * Default constructor for Student
     * Calls the parent class (Person) default constructor using super()
     */
    public Student() {
        super();  // Call the parent class constructor
        this.studentId = "UNKNOWN";
        this.major = "Undeclared";
        this.yearOfStudy = 1;
        this.courses = new ArrayList<>();  // Initialize empty list
        this.gpa = 0.0;
    }
    
    /**
     * Parameterized constructor for Student
     * 
     * @param firstName - student's first name
     * @param lastName - student's last name
     * @param age - student's age
     * @param email - student's email
     * @param studentId - unique student ID
     * @param major - student's major field of study
     * @param yearOfStudy - year of study (1-4)
     */
    public Student(String firstName, String lastName, int age, String email,
                   String studentId, String major, int yearOfStudy) {
        // Call the parent class constructor with parameters
        super(firstName, lastName, age, email);
        
        // Initialize Student-specific fields
        this.studentId = studentId;
        this.major = major;
        this.yearOfStudy = yearOfStudy;
        this.courses = new ArrayList<>();
        this.gpa = 0.0;
    }
    
    // Getter methods for Student-specific fields
    
    /**
     * Gets the student's ID
     * @return the student ID
     */
    public String getStudentId() {
        return studentId;
    }
    
    /**
     * Gets the student's major
     * @return the major
     */
    public String getMajor() {
        return major;
    }
    
    /**
     * Gets the student's year of study
     * @return the year of study
     */
    public int getYearOfStudy() {
        return yearOfStudy;
    }
    
    /**
     * Gets the student's GPA
     * @return the GPA
     */
    public double getGpa() {
        return gpa;
    }
    
    /**
     * Gets a copy of the student's courses list
     * Returns a new ArrayList to prevent external modification
     * @return a list of courses
     */
    public List<String> getCourses() {
        return new ArrayList<>(courses);  // Return a copy to maintain encapsulation
    }
    
    // Setter methods for Student-specific fields
    
    /**
     * Sets the student's ID
     * @param studentId - the new student ID
     */
    public void setStudentId(String studentId) {
        if (studentId != null && !studentId.trim().isEmpty()) {
            this.studentId = studentId;
        } else {
            System.out.println("Invalid student ID provided!");
        }
    }
    
    /**
     * Sets the student's major
     * @param major - the new major
     */
    public void setMajor(String major) {
        if (major != null && !major.trim().isEmpty()) {
            this.major = major;
        } else {
            System.out.println("Invalid major provided!");
        }
    }
    
    /**
     * Sets the student's year of study
     * @param yearOfStudy - the new year of study (1-4)
     */
    public void setYearOfStudy(int yearOfStudy) {
        if (yearOfStudy >= 1 && yearOfStudy <= 4) {
            this.yearOfStudy = yearOfStudy;
        } else {
            System.out.println("Invalid year of study! Must be between 1 and 4.");
        }
    }
    
    /**
     * Sets the student's GPA
     * @param gpa - the new GPA (0.0 - 4.0)
     */
    public void setGpa(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        } else {
            System.out.println("Invalid GPA! Must be between 0.0 and 4.0.");
        }
    }
    
    // Methods specific to Student class
    
    /**
     * Adds a course to the student's course list
     * @param courseName - the name of the course to add
     */
    public void addCourse(String courseName) {
        if (courseName != null && !courseName.trim().isEmpty()) {
            courses.add(courseName);
            System.out.println("Course '" + courseName + "' added successfully!");
        } else {
            System.out.println("Invalid course name provided!");
        }
    }
    
    /**
     * Removes a course from the student's course list
     * @param courseName - the name of the course to remove
     * @return true if the course was removed, false if not found
     */
    public boolean removeCourse(String courseName) {
        boolean removed = courses.remove(courseName);
        if (removed) {
            System.out.println("Course '" + courseName + "' removed successfully!");
        } else {
            System.out.println("Course '" + courseName + "' not found!");
        }
        return removed;
    }
    
    /**
     * Gets the number of courses the student is taking
     * @return the number of courses
     */
    public int getCourseCount() {
        return courses.size();
    }
    
    /**
     * Checks if the student is taking a specific course
     * @param courseName - the course name to check
     * @return true if the student is taking the course, false otherwise
     */
    public boolean isTakingCourse(String courseName) {
        return courses.contains(courseName);
    }
    
    /**
     * Gets the student's academic level based on year of study
     * @return the academic level as a string
     */
    public String getAcademicLevel() {
        switch (yearOfStudy) {
            case 1:
                return "Freshman";
            case 2:
                return "Sophomore";
            case 3:
                return "Junior";
            case 4:
                return "Senior";
            default:
                return "Unknown";
        }
    }
    
    /**
     * Checks if the student is on the honor roll (GPA >= 3.5)
     * @return true if the student is on the honor roll, false otherwise
     */
    public boolean isOnHonorRoll() {
        return gpa >= 3.5;
    }
    
    /**
     * Override the introduce() method from the parent class
     * This demonstrates method overriding - providing a different implementation
     * while keeping the same method signature
     */
    @Override
    public void introduce() {
        // Call the parent class introduce() method first
        super.introduce();
        
        // Add Student-specific information
        System.out.println("I am a " + getAcademicLevel() + " studying " + major + 
                          " with student ID: " + studentId);
        System.out.println("My current GPA is: " + gpa);
        System.out.println("I am taking " + getCourseCount() + " courses this semester.");
        
        if (isOnHonorRoll()) {
            System.out.println("I am on the honor roll! 🎉");
        }
    }
    
    /**
     * Displays all courses the student is taking
     */
    public void displayCourses() {
        if (courses.isEmpty()) {
            System.out.println("No courses registered yet.");
        } else {
            System.out.println("Courses I'm taking:");
            // Use enhanced for loop to iterate through the list
            for (String course : courses) {
                System.out.println("- " + course);
            }
        }
    }
    
    /**
     * Override toString() method to include Student-specific information
     * @return string representation of the Student object
     */
    @Override
    public String toString() {
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", major='" + major + '\'' +
                ", yearOfStudy=" + yearOfStudy +
                ", gpa=" + gpa +
                ", courses=" + courses +
                "} " + super.toString();  // Include parent class information
    }
}
