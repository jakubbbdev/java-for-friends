package dev.jakub.learning.utils;

import dev.jakub.learning.model.Person;
import dev.jakub.learning.model.Student;
import dev.jakub.learning.model.Teacher;
import dev.jakub.learning.model.School;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * DataGenerator class provides methods to generate sample data for testing and demonstration.
 * This class demonstrates:
 * - Static utility methods
 * - Random data generation
 * - Arrays and collections
 * - String manipulation
 * - Method chaining
 * - Factory pattern concepts
 */
public class DataGenerator {
    
    // Static Random object for generating random data
    private static Random random = new Random();
    
    // Sample data arrays
    private static final String[] FIRST_NAMES = {
        "John", "Jane", "Michael", "Sarah", "David", "Emily", "Robert", "Jessica",
        "William", "Ashley", "James", "Amanda", "Christopher", "Jennifer", "Daniel",
        "Lisa", "Matthew", "Nancy", "Anthony", "Karen", "Mark", "Betty", "Donald",
        "Helen", "Steven", "Sandra", "Paul", "Donna", "Andrew", "Carol", "Joshua",
        "Ruth", "Kenneth", "Sharon", "Kevin", "Michelle", "Brian", "Laura", "George",
        "Sarah", "Timothy", "Kimberly", "Jason", "Deborah", "Jeffrey", "Dorothy"
    };
    
    private static final String[] LAST_NAMES = {
        "Smith", "Johnson", "Williams", "Brown", "Jones", "Garcia", "Miller", "Davis",
        "Rodriguez", "Martinez", "Hernandez", "Lopez", "Gonzalez", "Wilson", "Anderson",
        "Thomas", "Taylor", "Moore", "Jackson", "Martin", "Lee", "Perez", "Thompson",
        "White", "Harris", "Sanchez", "Clark", "Ramirez", "Lewis", "Robinson", "Walker",
        "Young", "Allen", "King", "Wright", "Scott", "Torres", "Nguyen", "Hill", "Flores",
        "Green", "Adams", "Nelson", "Baker", "Hall", "Rivera", "Campbell", "Mitchell"
    };
    
    private static final String[] MAJORS = {
        "Computer Science", "Mathematics", "Physics", "Chemistry", "Biology",
        "Engineering", "Business Administration", "Psychology", "English Literature",
        "History", "Art", "Music", "Economics", "Political Science", "Sociology"
    };
    
    private static final String[] SUBJECTS = {
        "Java Programming", "Data Structures", "Algorithms", "Database Systems",
        "Web Development", "Software Engineering", "Computer Networks", "Operating Systems",
        "Calculus", "Linear Algebra", "Statistics", "Discrete Mathematics",
        "Physics I", "Physics II", "Chemistry I", "Chemistry II", "Biology I", "Biology II",
        "English Composition", "American Literature", "World History", "Art History",
        "Music Theory", "Economics", "Political Science", "Psychology"
    };
    
    private static final String[] SCHOOL_NAMES = {
        "University of Technology", "State College", "Metropolitan University",
        "Community College", "Technical Institute", "Liberal Arts College",
        "Research University", "Online University", "International School"
    };
    
    private static final String[] ADDRESSES = {
        "123 Main Street, City, State 12345",
        "456 Oak Avenue, Town, State 67890",
        "789 Pine Road, Village, State 11111",
        "321 Elm Street, City, State 22222",
        "654 Maple Drive, Town, State 33333"
    };
    
    /**
     * Private constructor to prevent instantiation
     */
    private DataGenerator() {
        // This constructor is intentionally empty
    }
    
    /**
     * Generates a random first name
     * @return a random first name
     */
    public static String generateFirstName() {
        return FIRST_NAMES[random.nextInt(FIRST_NAMES.length)];
    }
    
    /**
     * Generates a random last name
     * @return a random last name
     */
    public static String generateLastName() {
        return LAST_NAMES[random.nextInt(LAST_NAMES.length)];
    }
    
    /**
     * Generates a random full name
     * @return a random full name (first name + last name)
     */
    public static String generateFullName() {
        return generateFirstName() + " " + generateLastName();
    }
    
    /**
     * Generates a random email address
     * @param firstName - the first name to use
     * @param lastName - the last name to use
     * @return a random email address
     */
    public static String generateEmail(String firstName, String lastName) {
        String[] domains = {"gmail.com", "yahoo.com", "hotmail.com", "outlook.com", "university.edu"};
        String domain = domains[random.nextInt(domains.length)];
        return firstName.toLowerCase() + "." + lastName.toLowerCase() + "@" + domain;
    }
    
    /**
     * Generates a random age within a specified range
     * @param minAge - minimum age
     * @param maxAge - maximum age
     * @return a random age
     */
    public static int generateAge(int minAge, int maxAge) {
        return random.nextInt(maxAge - minAge + 1) + minAge;
    }
    
    /**
     * Generates a random student ID
     * @return a random student ID
     */
    public static String generateStudentId() {
        int year = 2020 + random.nextInt(5); // Years 2020-2024
        int number = 1000 + random.nextInt(9000); // Numbers 1000-9999
        return "STU" + year + number;
    }
    
    /**
     * Generates a random employee ID
     * @return a random employee ID
     */
    public static String generateEmployeeId() {
        int number = 1000 + random.nextInt(9000); // Numbers 1000-9999
        return "EMP" + number;
    }
    
    /**
     * Generates a random major
     * @return a random major
     */
    public static String generateMajor() {
        return MAJORS[random.nextInt(MAJORS.length)];
    }
    
    /**
     * Generates a random subject
     * @return a random subject
     */
    public static String generateSubject() {
        return SUBJECTS[random.nextInt(SUBJECTS.length)];
    }
    
    /**
     * Generates a random GPA
     * @return a random GPA between 0.0 and 4.0
     */
    public static double generateGPA() {
        return Math.round(random.nextDouble() * 4.0 * 100.0) / 100.0; // Round to 2 decimal places
    }
    
    /**
     * Generates a random salary
     * @param minSalary - minimum salary
     * @param maxSalary - maximum salary
     * @return a random salary
     */
    public static double generateSalary(double minSalary, double maxSalary) {
        return Math.round(random.nextDouble() * (maxSalary - minSalary) + minSalary);
    }
    
    /**
     * Generates a random school name
     * @return a random school name
     */
    public static String generateSchoolName() {
        return SCHOOL_NAMES[random.nextInt(SCHOOL_NAMES.length)];
    }
    
    /**
     * Generates a random address
     * @return a random address
     */
    public static String generateAddress() {
        return ADDRESSES[random.nextInt(ADDRESSES.length)];
    }
    
    /**
     * Generates a random Person object
     * @return a random Person object
     */
    public static Person generatePerson() {
        String firstName = generateFirstName();
        String lastName = generateLastName();
        int age = generateAge(18, 80);
        String email = generateEmail(firstName, lastName);
        
        return new Person(firstName, lastName, age, email);
    }
    
    /**
     * Generates a random Student object
     * @return a random Student object
     */
    public static Student generateStudent() {
        String firstName = generateFirstName();
        String lastName = generateLastName();
        int age = generateAge(18, 25);
        String email = generateEmail(firstName, lastName);
        String studentId = generateStudentId();
        String major = generateMajor();
        int yearOfStudy = random.nextInt(4) + 1; // Years 1-4
        
        Student student = new Student(firstName, lastName, age, email, studentId, major, yearOfStudy);
        student.setGpa(generateGPA());
        
        // Add some random courses
        int courseCount = random.nextInt(5) + 3; // 3-7 courses
        for (int i = 0; i < courseCount; i++) {
            student.addCourse(generateSubject());
        }
        
        return student;
    }
    
    /**
     * Generates a random Teacher object
     * @return a random Teacher object
     */
    public static Teacher generateTeacher() {
        String firstName = generateFirstName();
        String lastName = generateLastName();
        int age = generateAge(25, 65);
        String email = generateEmail(firstName, lastName);
        String employeeId = generateEmployeeId();
        Teacher.Department department = Teacher.Department.values()[random.nextInt(Teacher.Department.values().length)];
        int yearsOfExperience = random.nextInt(20) + 1; // 1-20 years
        double salary = generateSalary(40000, 100000);
        boolean isFullTime = random.nextBoolean();
        
        Teacher teacher = new Teacher(firstName, lastName, age, email, employeeId, 
                                    department, yearsOfExperience, salary, isFullTime);
        
        // Add some random subjects
        int subjectCount = random.nextInt(4) + 2; // 2-5 subjects
        for (int i = 0; i < subjectCount; i++) {
            teacher.addSubject(generateSubject());
        }
        
        return teacher;
    }
    
    /**
     * Generates a random School object
     * @return a random School object
     */
    public static School generateSchool() {
        String schoolName = generateSchoolName();
        String address = generateAddress();
        int maxStudents = 500 + random.nextInt(1000); // 500-1499 students
        int maxTeachers = 50 + random.nextInt(100); // 50-149 teachers
        
        return new School(schoolName, address, maxStudents, maxTeachers);
    }
    
    /**
     * Generates a list of random Student objects
     * @param count - number of students to generate
     * @return a list of random Student objects
     */
    public static List<Student> generateStudents(int count) {
        List<Student> students = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            students.add(generateStudent());
        }
        return students;
    }
    
    /**
     * Generates a list of random Teacher objects
     * @param count - number of teachers to generate
     * @return a list of random Teacher objects
     */
    public static List<Teacher> generateTeachers(int count) {
        List<Teacher> teachers = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            teachers.add(generateTeacher());
        }
        return teachers;
    }
    
    /**
     * Generates a list of random Person objects
     * @param count - number of persons to generate
     * @return a list of random Person objects
     */
    public static List<Person> generatePersons(int count) {
        List<Person> persons = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            persons.add(generatePerson());
        }
        return persons;
    }
    
    /**
     * Populates a school with random students and teachers
     * @param school - the school to populate
     * @param studentCount - number of students to add
     * @param teacherCount - number of teachers to add
     */
    public static void populateSchool(School school, int studentCount, int teacherCount) {
        // Add students
        List<Student> students = generateStudents(studentCount);
        for (Student student : students) {
            school.addStudent(student);
        }
        
        // Add teachers
        List<Teacher> teachers = generateTeachers(teacherCount);
        for (Teacher teacher : teachers) {
            school.addTeacher(teacher);
        }
        
        System.out.println("School populated with " + studentCount + " students and " + teacherCount + " teachers!");
    }
    
    /**
     * Generates a random boolean value
     * @return a random boolean value
     */
    public static boolean generateBoolean() {
        return random.nextBoolean();
    }
    
    /**
     * Generates a random integer within a range
     * @param min - minimum value
     * @param max - maximum value
     * @return a random integer
     */
    public static int generateInt(int min, int max) {
        return random.nextInt(max - min + 1) + min;
    }
    
    /**
     * Generates a random double within a range
     * @param min - minimum value
     * @param max - maximum value
     * @return a random double
     */
    public static double generateDouble(double min, double max) {
        return random.nextDouble() * (max - min) + min;
    }
}
