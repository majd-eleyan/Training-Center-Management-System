package finalproject;

import java.util.ArrayList;

public class TrainingCenter {

    // to store  data
    private ArrayList<Student> students;
    private ArrayList<Trainer> trainers;
    private ArrayList<Course>  courses;

    // Constructor
    public TrainingCenter() {
        students = new ArrayList<>();
        trainers = new ArrayList<>();
        courses  = new ArrayList<>();
    }

    // addStudent
    public void addStudent(Student s) {
        students.add(s);
        System.out.println("=== Student added successfully: " + s.getName()+" ===");
    }

    // addStudent Overloading 
    public void addStudent(String id, String name, int age, String course) {
        Student s = new Student(id, name, age, course);
        students.add(s);
        System.out.println("=== Student added successfully: " + s.getName()+" ===");
    }

    // Add Trainer
    public void addTrainer(Trainer t) {
        trainers.add(t);
        System.out.println("=== Trainer added successfully: " + t.getName()+" ===");
    }

    // Add Course
    public void addCourse(Course c) {
        courses.add(c);
        System.out.println("=== Course added successfully: " + c.getCourseName()+" ===");
    }

    public void displayStudents() {
        System.out.println("\n===== ALL STUDENTS =====");
        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            for (Student s : students) {
                s.displayInfo();  
            }
        }
        System.out.println("\nTotal Students: " + Student.getStudentCount());
    }

    public void displayTrainers() {
        System.out.println("\n===== ALL TRAINERS =====");
        if (trainers.isEmpty()) {
            System.out.println("No trainers found.");
        } else {
            for (Trainer t : trainers) {
                t.displayInfo();
            }
        }
    }

    public void displayCourses() {
        System.out.println("\n===== ALL COURSES =====");
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
        } else {
            for (Course c : courses) {
                System.out.println(c.toString());
               
            }
        }
    }

    
    // Search Student by ID 
    public Student searchStudent(String id) {
        for (Student s : students) {
            if (s.getId().equals(id)) {
                return s;
            }
        }
        return null;
    }

    // Search Trainer by ID
    public Trainer searchTrainer(String id) {
        for (Trainer t : trainers) {
            if (t.getId().equals(id)) {
                return t;
            }
        }
        return null;
    }
}
