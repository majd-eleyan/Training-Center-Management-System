package finalproject;

public class Student extends Person {

    private String courseName;
    private static int studentCount = 0;  // Counts the total number of Student object

    
    //Default Constructor 
    public Student() {
        this("", "", 0, "");  // call the parameterized constructor
    }

    //Parameterized Constructor
    public Student(String id, String name, int age, String courseName) {
        super(id, name, age);   //Person constructor
        this.courseName = courseName;
        studentCount++;         // increment count every time a student is created
    }
    
    public Student(Student other) {
    // استدعاء الكونستركتور في نفس الكلاس  
        this(other.getId(), other.getName(), other.getAge(), other.getCourseName());
    }

    //Getters and Setters

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public static int getStudentCount() {
        return studentCount;
    }

    //Override Methods
    @Override
    public void displayInfo() {
        System.out.println(" >> Student Info <<");
        System.out.println("ID : " + getId());
        System.out.println("Name : " + getName());
        System.out.println("Age : " + getAge());
        System.out.println("Course : " + courseName);
        System.out.println("--------------------");
    }

    @Override
    public String toString() {
        return "Student => ID=" + getId() + ", Name=" + getName()
                + ", Age=" + getAge() + ", Course=" + courseName;
    }

   //++++++++++++++++++++++++++++++++++++++++++++++++++
    @Override
    public boolean equals(Object obj) {
        if (this == obj) // لو كانو نفس الاوبجيكت
            return true;         
        if (obj == null)  // لو فارغ
            return false;       
        if (!(obj instanceof Student)) 
            return false;  // type check

        Student other = (Student) obj;
        return this.getId().equals(other.getId());  // IDالمقرانة بين ال 
    }
}
