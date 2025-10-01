package dev.jakub.learning;

import dev.jakub.learning.model.*;
import dev.jakub.learning.utils.InputHelper;
import dev.jakub.learning.utils.DataGenerator;

import java.util.List;

/**
 * Main class demonstrating comprehensive Java programming concepts.
 * 
 * This program showcases:
 * - Object-Oriented Programming (OOP) principles
 * - Inheritance and polymorphism
 * - Encapsulation and abstraction
 * - Collections (ArrayList, List)
 * - Exception handling concepts
 * - Package organization
 * - Static methods and fields
 * - Method overloading and overriding
 * - Input validation and user interaction
 * - Data generation and management
 */
public class Main {
    
    // Static fields - belong to the class, not individual instances
    private static School currentSchool;
    
    /**
     * Main method - entry point of the Java application
     * @param args - command line arguments
     */
    public static void main(String[] args) {
        
        // Display welcome message
        displayWelcomeMessage();
        
        // Demonstrate basic Java concepts
        demonstrateBasicConcepts();
        
        // Create and demonstrate objects
        demonstrateObjectCreation();
        
        // Demonstrate inheritance and polymorphism
        demonstrateInheritanceAndPolymorphism();
        
        // Demonstrate collections and data management
        demonstrateCollectionsAndDataManagement();
        
        // Demonstrate school management system
        demonstrateSchoolManagementSystem();
        
        // Interactive menu system
        runInteractiveMenu();
        
        // Clean up resources
        cleanup();
        
        System.out.println("\n=== PROGRAM COMPLETED SUCCESSFULLY ===");
        System.out.println("Thank you for learning Java programming!");
    }
    
    /**
     * Displays a welcome message and program overview
     */
    private static void displayWelcomeMessage() {
        System.out.println("=".repeat(60));
        System.out.println("    WELCOME TO COMPREHENSIVE JAVA LEARNING PROGRAM");
        System.out.println("=".repeat(60));
        System.out.println("This program demonstrates various Java programming concepts:");
        System.out.println("• Object-Oriented Programming (OOP)");
        System.out.println("• Inheritance and Polymorphism");
        System.out.println("• Encapsulation and Abstraction");
        System.out.println("• Collections and Data Management");
        System.out.println("• Exception Handling Concepts");
        System.out.println("• Package Organization");
        System.out.println("• Static Methods and Fields");
        System.out.println("• Method Overloading and Overriding");
        System.out.println("=".repeat(60));
        System.out.println();
    }
    
    /**
     * Demonstrates basic Java programming concepts
     */
    private static void demonstrateBasicConcepts() {
        System.out.println("=== DEMONSTRATING BASIC JAVA CONCEPTS ===");
        
        // Variables and data types
        System.out.println("\n1. Variables and Data Types:");
        int age = 25;
        double height = 1.75;
        String name = "Jakub";
        boolean isLearning = true;
        char grade = 'A';
        
        System.out.println("   Name: " + name + " (String)");
        System.out.println("   Age: " + age + " (int)");
        System.out.println("   Height: " + height + " meters (double)");
        System.out.println("   Is Learning: " + isLearning + " (boolean)");
        System.out.println("   Grade: " + grade + " (char)");
        
        // Arrays
        System.out.println("\n2. Arrays:");
        String[] programmingLanguages = {"Java", "Python", "JavaScript", "C++", "C#"};
        System.out.println("   Programming Languages:");
        for (int i = 0; i < programmingLanguages.length; i++) {
            System.out.println("   " + (i + 1) + ". " + programmingLanguages[i]);
        }
        
        // Enhanced for loop
        System.out.println("\n3. Enhanced For Loop:");
        System.out.println("   Languages (using enhanced for loop):");
        for (String language : programmingLanguages) {
            System.out.println("   - " + language);
        }
        
        // Conditional statements
        System.out.println("\n4. Conditional Statements:");
        if (age >= 18) {
            System.out.println("   You are an adult!");
        } else {
            System.out.println("   You are a minor.");
        }
        
        // Switch statement
        System.out.println("\n5. Switch Statement:");
        switch (grade) {
            case 'A':
                System.out.println("   Excellent work!");
                break;
            case 'B':
                System.out.println("   Good job!");
                break;
            case 'C':
                System.out.println("   Not bad!");
                break;
            default:
                System.out.println("   Keep trying!");
        }
        
        // Method calls
        System.out.println("\n6. Method Calls:");
        int sum = addNumbers(10, 20);
        System.out.println("   Sum of 10 and 20 is: " + sum);
        
        System.out.println("\n" + "=".repeat(50));
    }
    
    /**
     * Demonstrates object creation and basic OOP concepts
     */
    private static void demonstrateObjectCreation() {
        System.out.println("\n=== DEMONSTRATING OBJECT CREATION ===");
        
        // Create Person objects
        System.out.println("\n1. Creating Person Objects:");
        Person person1 = new Person("John", "Doe", 30, "john.doe@email.com");
        Person person2 = new Person("Jane", "Smith");
        
        System.out.println("   Person 1: " + person1.getFullName());
        System.out.println("   Person 2: " + person2.getFullName());
        
        // Demonstrate getter and setter methods
        System.out.println("\n2. Using Getter and Setter Methods:");
        person2.setAge(25);
        person2.setEmail("jane.smith@email.com");
        System.out.println("   Updated Person 2 age: " + person2.getAge());
        System.out.println("   Updated Person 2 email: " + person2.getEmail());
        
        // Demonstrate method calls
        System.out.println("\n3. Calling Object Methods:");
        person1.introduce();
        person2.introduce();
        
        // Demonstrate toString() method
        System.out.println("\n4. Using toString() Method:");
        System.out.println("   Person 1 details: " + person1.toString());
        
        System.out.println("\n" + "=".repeat(50));
    }
    
    /**
     * Demonstrates inheritance and polymorphism
     */
    private static void demonstrateInheritanceAndPolymorphism() {
        System.out.println("\n=== DEMONSTRATING INHERITANCE AND POLYMORPHISM ===");
        
        // Create Student and Teacher objects
        System.out.println("\n1. Creating Student and Teacher Objects:");
        Student student = new Student("Alice", "Johnson", 20, "alice.johnson@university.edu",
                                    "STU2024001", "Computer Science", 2);
        student.setGpa(3.8);
        student.addCourse("Java Programming");
        student.addCourse("Data Structures");
        student.addCourse("Algorithms");
        
        Teacher teacher = new Teacher("Dr. Smith", "Brown", 45, "smith.brown@university.edu",
                                    "EMP001", Teacher.Department.COMPUTER_SCIENCE, 15, 75000, true);
        teacher.addSubject("Java Programming");
        teacher.addSubject("Software Engineering");
        teacher.addSubject("Database Systems");
        
        // Demonstrate inheritance - Student and Teacher inherit from Person
        System.out.println("\n2. Inheritance Demonstration:");
        System.out.println("   Student inherits from Person:");
        System.out.println("   - Can access Person methods: " + student.getFullName());
        System.out.println("   - Can access Person methods: " + student.getAge());
        System.out.println("   - Has Student-specific methods: " + student.getStudentId());
        
        // Demonstrate polymorphism - same method name, different behavior
        System.out.println("\n3. Polymorphism Demonstration:");
        System.out.println("   Calling introduce() method on different objects:");
        student.introduce();
        System.out.println();
        teacher.introduce();
        
        // Demonstrate method overriding
        System.out.println("\n4. Method Overriding Demonstration:");
        System.out.println("   Both Student and Teacher override the introduce() method");
        System.out.println("   from the Person class, providing their own implementation.");
        
        // Demonstrate instanceof operator
        System.out.println("\n5. instanceof Operator Demonstration:");
        System.out.println("   student instanceof Person: " + (student instanceof Person));
        System.out.println("   student instanceof Student: " + (student instanceof Student));
        System.out.println("   teacher instanceof Person: " + (teacher instanceof Person));
        System.out.println("   teacher instanceof Teacher: " + (teacher instanceof Teacher));
        
        System.out.println("\n" + "=".repeat(50));
    }
    
    /**
     * Demonstrates collections and data management
     */
    private static void demonstrateCollectionsAndDataManagement() {
        System.out.println("\n=== DEMONSTRATING COLLECTIONS AND DATA MANAGEMENT ===");
        
        // Create a school and populate it with data
        System.out.println("\n1. Creating and Populating School:");
        currentSchool = new School("Tech University", "123 Tech Street, Tech City, TC 12345", 1000, 100);
        
        // Generate sample data
        List<Student> students = DataGenerator.generateStudents(5);
        List<Teacher> teachers = DataGenerator.generateTeachers(3);
        
        // Add students to school
        for (Student student : students) {
            currentSchool.addStudent(student);
        }
        
        // Add teachers to school
        for (Teacher teacher : teachers) {
            currentSchool.addTeacher(teacher);
        }
        
        // Display school information
        System.out.println("\n2. School Information:");
        currentSchool.displaySchoolInfo();
        
        // Display statistics
        System.out.println("\n3. School Statistics:");
        currentSchool.displayStatistics();
        
        // Demonstrate search functionality
        System.out.println("\n4. Search Functionality:");
        if (!students.isEmpty()) {
            Student firstStudent = students.get(0);
            System.out.println("   Searching for student with ID: " + firstStudent.getStudentId());
            Student foundStudent = currentSchool.findStudentById(firstStudent.getStudentId());
            if (foundStudent != null) {
                System.out.println("   Found student: " + foundStudent.getFullName());
            }
        }
        
        // Demonstrate filtering
        System.out.println("\n5. Filtering Students by Major:");
        List<Student> csStudents = currentSchool.findStudentsByMajor("Computer Science");
        System.out.println("   Computer Science students: " + csStudents.size());
        
        System.out.println("\n" + "=".repeat(50));
    }
    
    /**
     * Demonstrates the school management system
     */
    private static void demonstrateSchoolManagementSystem() {
        System.out.println("\n=== DEMONSTRATING SCHOOL MANAGEMENT SYSTEM ===");
        
        if (currentSchool == null) {
            System.out.println("No school available for demonstration.");
            return;
        }
        
        // Display all students
        System.out.println("\n1. All Students:");
        currentSchool.displayAllStudents();
        
        // Display all teachers
        System.out.println("\n2. All Teachers:");
        currentSchool.displayAllTeachers();
        
        // Demonstrate student operations
        System.out.println("\n3. Student Operations:");
        if (!currentSchool.getStudents().isEmpty()) {
            Student student = currentSchool.getStudents().get(0);
            System.out.println("   Student: " + student.getFullName());
            System.out.println("   Courses: " + student.getCourseCount());
            student.displayCourses();
            System.out.println("   Is on honor roll: " + student.isOnHonorRoll());
        }
        
        // Demonstrate teacher operations
        System.out.println("\n4. Teacher Operations:");
        if (!currentSchool.getTeachers().isEmpty()) {
            Teacher teacher = currentSchool.getTeachers().get(0);
            System.out.println("   Teacher: " + teacher.getFullName());
            System.out.println("   Department: " + teacher.getDepartment().getDisplayName());
            System.out.println("   Experience Level: " + teacher.getExperienceLevel());
            System.out.println("   Can teach " + teacher.getSubjectCount() + " subjects");
            System.out.println("   Is eligible for promotion: " + teacher.isEligibleForPromotion());
        }
        
        System.out.println("\n" + "=".repeat(50));
    }
    
    /**
     * Runs an interactive menu system
     */
    private static void runInteractiveMenu() {
        System.out.println("\n=== INTERACTIVE MENU SYSTEM ===");
        System.out.println("This demonstrates user input handling and menu systems.");
        
        String[] menuOptions = {
            "View School Information",
            "View All Students",
            "View All Teachers",
            "Search for Student",
            "Search for Teacher",
            "Add New Student",
            "Add New Teacher",
            "Exit"
        };
        
        boolean running = true;
        while (running) {
            System.out.println("\n--- Main Menu ---");
            int choice = InputHelper.getMenuChoice("Please select an option:", menuOptions);
            
            switch (choice) {
                case 0: // View School Information
                    if (currentSchool != null) {
                        currentSchool.displaySchoolInfo();
                    } else {
                        System.out.println("No school available.");
                    }
                    break;
                    
                case 1: // View All Students
                    if (currentSchool != null) {
                        currentSchool.displayAllStudents();
                    } else {
                        System.out.println("No school available.");
                    }
                    break;
                    
                case 2: // View All Teachers
                    if (currentSchool != null) {
                        currentSchool.displayAllTeachers();
                    } else {
                        System.out.println("No school available.");
                    }
                    break;
                    
                case 3: // Search for Student
                    if (currentSchool != null) {
                        String studentId = InputHelper.getStringInput("Enter student ID to search");
                        Student foundStudent = currentSchool.findStudentById(studentId);
                        if (foundStudent != null) {
                            foundStudent.introduce();
                        }
                    } else {
                        System.out.println("No school available.");
                    }
                    break;
                    
                case 4: // Search for Teacher
                    if (currentSchool != null) {
                        String employeeId = InputHelper.getStringInput("Enter employee ID to search");
                        Teacher foundTeacher = currentSchool.findTeacherById(employeeId);
                        if (foundTeacher != null) {
                            foundTeacher.introduce();
                        }
                    } else {
                        System.out.println("No school available.");
                    }
                    break;
                    
                case 5: // Add New Student
                    if (currentSchool != null) {
                        addNewStudent();
                    } else {
                        System.out.println("No school available.");
                    }
                    break;
                    
                case 6: // Add New Teacher
                    if (currentSchool != null) {
                        addNewTeacher();
                    } else {
                        System.out.println("No school available.");
                    }
                    break;
                    
                case 7: // Exit
                    System.out.println("Exiting interactive menu...");
                    running = false;
                    break;
                    
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            
            if (running && choice != 7) {
                InputHelper.pause("Press Enter to continue...");
            }
        }
        
        System.out.println("\n" + "=".repeat(50));
    }
    
    /**
     * Adds a new student through user input
     */
    private static void addNewStudent() {
        System.out.println("\n--- Adding New Student ---");
        
        String firstName = InputHelper.getStringInput("Enter first name", false);
        String lastName = InputHelper.getStringInput("Enter last name", false);
        int age = InputHelper.getIntInput("Enter age", 18, 100);
        String email = InputHelper.getStringInput("Enter email");
        String studentId = InputHelper.getStringInput("Enter student ID");
        String major = InputHelper.getStringInput("Enter major");
        int yearOfStudy = InputHelper.getIntInput("Enter year of study", 1, 4);
        
        Student newStudent = new Student(firstName, lastName, age, email, studentId, major, yearOfStudy);
        
        // Add some courses
        boolean addCourses = InputHelper.getBooleanInput("Would you like to add courses?");
        while (addCourses) {
            String course = InputHelper.getStringInput("Enter course name");
            newStudent.addCourse(course);
            addCourses = InputHelper.getBooleanInput("Add another course?");
        }
        
        if (currentSchool.addStudent(newStudent)) {
            System.out.println("Student added successfully!");
        } else {
            System.out.println("Failed to add student.");
        }
    }
    
    /**
     * Adds a new teacher through user input
     */
    private static void addNewTeacher() {
        System.out.println("\n--- Adding New Teacher ---");
        
        String firstName = InputHelper.getStringInput("Enter first name", false);
        String lastName = InputHelper.getStringInput("Enter last name", false);
        int age = InputHelper.getIntInput("Enter age", 25, 100);
        String email = InputHelper.getStringInput("Enter email");
        String employeeId = InputHelper.getStringInput("Enter employee ID");
        
        // Display department options
        Teacher.Department[] departments = Teacher.Department.values();
        String[] departmentNames = new String[departments.length];
        for (int i = 0; i < departments.length; i++) {
            departmentNames[i] = departments[i].getDisplayName();
        }
        int deptChoice = InputHelper.getMenuChoice("Select department:", departmentNames);
        Teacher.Department department = departments[deptChoice];
        
        int yearsOfExperience = InputHelper.getIntInput("Enter years of experience", 0, 50);
        double salary = InputHelper.getDoubleInput("Enter salary", 30000, 150000);
        boolean isFullTime = InputHelper.getBooleanInput("Is this a full-time position?");
        
        Teacher newTeacher = new Teacher(firstName, lastName, age, email, employeeId, 
                                       department, yearsOfExperience, salary, isFullTime);
        
        // Add some subjects
        boolean addSubjects = InputHelper.getBooleanInput("Would you like to add subjects?");
        while (addSubjects) {
            String subject = InputHelper.getStringInput("Enter subject name");
            newTeacher.addSubject(subject);
            addSubjects = InputHelper.getBooleanInput("Add another subject?");
        }
        
        if (currentSchool.addTeacher(newTeacher)) {
            System.out.println("Teacher added successfully!");
        } else {
            System.out.println("Failed to add teacher.");
        }
    }
    
    /**
     * Cleans up resources
     */
    private static void cleanup() {
        System.out.println("\n=== CLEANING UP RESOURCES ===");
        System.out.println("Closing scanner and cleaning up...");
        InputHelper.closeScanner();
        System.out.println("Cleanup completed.");
    }
    
    /**
     * This is a custom method that adds two numbers and returns the result.
     * 
     * @param a - first number to add
     * @param b - second number to add
     * @return the sum of a and b
     */
    public static int addNumbers(int a, int b) {
        return a + b;  // Return the sum of the two parameters
    }
}
