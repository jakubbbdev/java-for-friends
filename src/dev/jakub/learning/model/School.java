package dev.jakub.learning.model;

import java.util.ArrayList;
import java.util.List;

/**
 * School class manages students and teachers, demonstrating:
 * - Composition (has-a relationship with Student and Teacher objects)
 * - Collections management (ArrayList, List)
 * - Search and filter operations
 * - Input validation
 * - Exception handling concepts
 * - Static methods for utility functions
 */
public class School {
    
    // Static field to track total number of schools
    private static int totalSchools = 0;
    
    // Instance fields
    private String schoolName;
    private String address;
    private List<Student> students;
    private List<Teacher> teachers;
    private int maxStudents;
    private int maxTeachers;
    
    /**
     * Default constructor
     */
    public School() {
        this.schoolName = "Unknown School";
        this.address = "Unknown Address";
        this.students = new ArrayList<>();
        this.teachers = new ArrayList<>();
        this.maxStudents = 1000;
        this.maxTeachers = 100;
        totalSchools++;
    }
    
    /**
     * Parameterized constructor
     * 
     * @param schoolName - name of the school
     * @param address - school address
     * @param maxStudents - maximum number of students allowed
     * @param maxTeachers - maximum number of teachers allowed
     */
    public School(String schoolName, String address, int maxStudents, int maxTeachers) {
        this.schoolName = schoolName;
        this.address = address;
        this.students = new ArrayList<>();
        this.teachers = new ArrayList<>();
        this.maxStudents = maxStudents;
        this.maxTeachers = maxTeachers;
        totalSchools++;
    }
    
    // Static methods
    
    /**
     * Gets the total number of schools created
     * @return total number of schools
     */
    public static int getTotalSchools() {
        return totalSchools;
    }
    
    // Getter methods
    
    public String getSchoolName() {
        return schoolName;
    }
    
    public String getAddress() {
        return address;
    }
    
    public int getMaxStudents() {
        return maxStudents;
    }
    
    public int getMaxTeachers() {
        return maxTeachers;
    }
    
    /**
     * Gets a copy of the students list
     * @return list of students
     */
    public List<Student> getStudents() {
        return new ArrayList<>(students);
    }
    
    /**
     * Gets a copy of the teachers list
     * @return list of teachers
     */
    public List<Teacher> getTeachers() {
        return new ArrayList<>(teachers);
    }
    
    /**
     * Gets the current number of students
     * @return number of students
     */
    public int getStudentCount() {
        return students.size();
    }
    
    /**
     * Gets the current number of teachers
     * @return number of teachers
     */
    public int getTeacherCount() {
        return teachers.size();
    }
    
    // Setter methods
    
    public void setSchoolName(String schoolName) {
        if (schoolName != null && !schoolName.trim().isEmpty()) {
            this.schoolName = schoolName;
        } else {
            System.out.println("Invalid school name provided!");
        }
    }
    
    public void setAddress(String address) {
        if (address != null && !address.trim().isEmpty()) {
            this.address = address;
        } else {
            System.out.println("Invalid address provided!");
        }
    }
    
    // Student management methods
    
    /**
     * Adds a student to the school
     * @param student - the student to add
     * @return true if added successfully, false otherwise
     */
    public boolean addStudent(Student student) {
        if (student == null) {
            System.out.println("Cannot add null student!");
            return false;
        }
        
        if (students.size() >= maxStudents) {
            System.out.println("School is at maximum capacity! Cannot add more students.");
            return false;
        }
        
        if (students.contains(student)) {
            System.out.println("Student is already enrolled in this school!");
            return false;
        }
        
        students.add(student);
        System.out.println("Student " + student.getFullName() + " added successfully!");
        return true;
    }
    
    /**
     * Removes a student from the school
     * @param student - the student to remove
     * @return true if removed successfully, false otherwise
     */
    public boolean removeStudent(Student student) {
        if (student == null) {
            System.out.println("Cannot remove null student!");
            return false;
        }
        
        boolean removed = students.remove(student);
        if (removed) {
            System.out.println("Student " + student.getFullName() + " removed successfully!");
        } else {
            System.out.println("Student not found in this school!");
        }
        return removed;
    }
    
    /**
     * Finds a student by student ID
     * @param studentId - the student ID to search for
     * @return the student if found, null otherwise
     */
    public Student findStudentById(String studentId) {
        if (studentId == null || studentId.trim().isEmpty()) {
            System.out.println("Invalid student ID provided!");
            return null;
        }
        
        // Use enhanced for loop to search through students
        for (Student student : students) {
            if (student.getStudentId().equals(studentId)) {
                return student;
            }
        }
        
        System.out.println("Student with ID '" + studentId + "' not found!");
        return null;
    }
    
    /**
     * Finds students by major
     * @param major - the major to search for
     * @return list of students with the specified major
     */
    public List<Student> findStudentsByMajor(String major) {
        List<Student> result = new ArrayList<>();
        
        if (major == null || major.trim().isEmpty()) {
            System.out.println("Invalid major provided!");
            return result;
        }
        
        for (Student student : students) {
            if (student.getMajor().equalsIgnoreCase(major)) {
                result.add(student);
            }
        }
        
        System.out.println("Found " + result.size() + " students majoring in " + major);
        return result;
    }
    
    // Teacher management methods
    
    /**
     * Adds a teacher to the school
     * @param teacher - the teacher to add
     * @return true if added successfully, false otherwise
     */
    public boolean addTeacher(Teacher teacher) {
        if (teacher == null) {
            System.out.println("Cannot add null teacher!");
            return false;
        }
        
        if (teachers.size() >= maxTeachers) {
            System.out.println("School has reached maximum teacher capacity!");
            return false;
        }
        
        if (teachers.contains(teacher)) {
            System.out.println("Teacher is already employed at this school!");
            return false;
        }
        
        teachers.add(teacher);
        System.out.println("Teacher " + teacher.getFullName() + " added successfully!");
        return true;
    }
    
    /**
     * Removes a teacher from the school
     * @param teacher - the teacher to remove
     * @return true if removed successfully, false otherwise
     */
    public boolean removeTeacher(Teacher teacher) {
        if (teacher == null) {
            System.out.println("Cannot remove null teacher!");
            return false;
        }
        
        boolean removed = teachers.remove(teacher);
        if (removed) {
            System.out.println("Teacher " + teacher.getFullName() + " removed successfully!");
        } else {
            System.out.println("Teacher not found at this school!");
        }
        return removed;
    }
    
    /**
     * Finds a teacher by employee ID
     * @param employeeId - the employee ID to search for
     * @return the teacher if found, null otherwise
     */
    public Teacher findTeacherById(String employeeId) {
        if (employeeId == null || employeeId.trim().isEmpty()) {
            System.out.println("Invalid employee ID provided!");
            return null;
        }
        
        for (Teacher teacher : teachers) {
            if (teacher.getEmployeeId().equals(employeeId)) {
                return teacher;
            }
        }
        
        System.out.println("Teacher with ID '" + employeeId + "' not found!");
        return null;
    }
    
    /**
     * Finds teachers by department
     * @param department - the department to search for
     * @return list of teachers in the specified department
     */
    public List<Teacher> findTeachersByDepartment(Teacher.Department department) {
        List<Teacher> result = new ArrayList<>();
        
        if (department == null) {
            System.out.println("Invalid department provided!");
            return result;
        }
        
        for (Teacher teacher : teachers) {
            if (teacher.getDepartment() == department) {
                result.add(teacher);
            }
        }
        
        System.out.println("Found " + result.size() + " teachers in " + department.getDisplayName() + " department");
        return result;
    }
    
    // Statistics and reporting methods
    
    /**
     * Displays school statistics
     */
    public void displayStatistics() {
        System.out.println("\n=== SCHOOL STATISTICS ===");
        System.out.println("School Name: " + schoolName);
        System.out.println("Address: " + address);
        System.out.println("Students: " + getStudentCount() + "/" + maxStudents);
        System.out.println("Teachers: " + getTeacherCount() + "/" + maxTeachers);
        
        // Calculate average GPA
        if (!students.isEmpty()) {
            double totalGPA = 0;
            for (Student student : students) {
                totalGPA += student.getGpa();
            }
            double averageGPA = totalGPA / students.size();
            System.out.println("Average GPA: " + String.format("%.2f", averageGPA));
        }
        
        // Count students by year
        int[] yearCount = new int[4];
        for (Student student : students) {
            int year = student.getYearOfStudy();
            if (year >= 1 && year <= 4) {
                yearCount[year - 1]++;
            }
        }
        
        System.out.println("Students by year:");
        String[] yearNames = {"Freshman", "Sophomore", "Junior", "Senior"};
        for (int i = 0; i < 4; i++) {
            System.out.println("  " + yearNames[i] + ": " + yearCount[i]);
        }
        
        System.out.println("========================");
    }
    
    /**
     * Displays all students
     */
    public void displayAllStudents() {
        System.out.println("\n=== ALL STUDENTS ===");
        if (students.isEmpty()) {
            System.out.println("No students enrolled.");
        } else {
            for (int i = 0; i < students.size(); i++) {
                Student student = students.get(i);
                System.out.println((i + 1) + ". " + student.getFullName() + 
                                 " (ID: " + student.getStudentId() + 
                                 ", Major: " + student.getMajor() + 
                                 ", GPA: " + student.getGpa() + ")");
            }
        }
        System.out.println("===================");
    }
    
    /**
     * Displays all teachers
     */
    public void displayAllTeachers() {
        System.out.println("\n=== ALL TEACHERS ===");
        if (teachers.isEmpty()) {
            System.out.println("No teachers employed.");
        } else {
            for (int i = 0; i < teachers.size(); i++) {
                Teacher teacher = teachers.get(i);
                System.out.println((i + 1) + ". " + teacher.getFullName() + 
                                 " (ID: " + teacher.getEmployeeId() + 
                                 ", Department: " + teacher.getDepartment().getDisplayName() + 
                                 ", Experience: " + teacher.getYearsOfExperience() + " years)");
            }
        }
        System.out.println("====================");
    }
    
    /**
     * Displays school information
     */
    public void displaySchoolInfo() {
        System.out.println("\n=== SCHOOL INFORMATION ===");
        System.out.println("Name: " + schoolName);
        System.out.println("Address: " + address);
        System.out.println("Capacity: " + maxStudents + " students, " + maxTeachers + " teachers");
        System.out.println("Current Enrollment: " + getStudentCount() + " students, " + getTeacherCount() + " teachers");
        System.out.println("===========================");
    }
    
    /**
     * Override toString() method
     * @return string representation of the School object
     */
    @Override
    public String toString() {
        return "School{" +
                "schoolName='" + schoolName + '\'' +
                ", address='" + address + '\'' +
                ", students=" + getStudentCount() +
                ", teachers=" + getTeacherCount() +
                ", maxStudents=" + maxStudents +
                ", maxTeachers=" + maxTeachers +
                '}';
    }
}
