package finalproject;


import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        TrainingCenter center = new TrainingCenter();
        Scanner in = new Scanner(System.in);

        Person p1 = new Student("01", "Majd", 20, "Java");
        Person p2 = new Trainer("02", "Tamer", 48, "OOP", 50.0, 12);

        System.out.println(" >>> Polymorphism Demo <<< ");
        p1.displayInfo();   //Student displayInfo()
        p2.displayInfo();   //Trainer displayInfo()
        System.out.println("=========================\n");

        while (true) {
            try {
                     // Main
                System.out.println("\n   (TRAINING CENTER MANAGEMENT SYSTEM )");
                System.out.println("1.Add Student");
                System.out.println("2.Add Trainer");
                System.out.println("3.Add Course");
                System.out.println("4.Display Students");
                System.out.println("5.Display Trainers");
                System.out.println("6.Display Courses");
                System.out.println("7.Search Student");
                System.out.println("8.Search Trainer");
                System.out.println("9.Compare Two Students");
                System.out.println("10.Display Trainer Salary");
                System.out.println("11.Exit");
                System.out.print("\nEnter your choice: ");

                int choice = in.nextInt();
                in.nextLine(); //تم وضعه لتنظيف الذاكرة بعد قراءة الرقم لكي لا يتخطى الإدخال التالي
          
                switch (choice) {

                    case 1:
                        System.out.println("\n > Add New Student < ");
                        System.out.print("Enter student ID: ");
                        String stId = in.nextLine();
                        System.out.print("Enter student name: ");
                        String stName = in.nextLine();
                        System.out.print("Enter student age: ");
                        int stAge = in.nextInt();
                        in.nextLine(); //  لتنظيف الذاكرة بعد قراءة الرقم لكي لا يتخطى الإدخال التالي
                        System.out.print("Enter Course Name: ");
                        String stCourse = in.nextLine();
                        center.addStudent(stId, stName, stAge, stCourse);// عمل اوبجيكت من بيانات المستخدم
                        break;

                    case 2:
                        System.out.println("\n > Add New Trainer < ");
                        System.out.print("Enter Trainer ID: ");
                        String trId = in.nextLine();
                        System.out.print("Enter Trainer Name: ");
                        String trName = in.nextLine();
                        System.out.print("Enter Age: ");
                        int trAge = in.nextInt();
                        in.nextLine();
                        System.out.print("Enter Specialization: ");
                        String trSpec = in.nextLine();
                        System.out.print("Enter Hourly Rate: ");
                        double trRate = in.nextDouble();
                        System.out.print("Enter Working Hours: ");
                        int trHours = in.nextInt();
                        in.nextLine();
                        Trainer trainer = new Trainer(trId, trName, trAge, trSpec, trRate, trHours); //انشاء كائن من بيانات المستخدم
                        center.addTrainer(trainer); // اضافته للمصفوفة
                        break;

                    case 3:                      
                        System.out.println("\n > Add New Course < ");
                        System.out.print("Enter Course ID: ");
                        String coId = in.nextLine();
                        System.out.print("Enter Course Name: ");
                        String coName = in.nextLine();
                        System.out.print("Enter Duration: ");
                        int duration = in.nextInt();
                        in.nextLine(); // //  لتنظيف الذاكرة بعد قراءة الرقم لكي لا يتخطى الإدخال التالي
                        
                        System.out.print("Enter Trainer ID to assign to this course: ");//عشان يكون لكل دورة مدرب لها 
                        String searchId = in.nextLine();
                        // ثم يخزن كائن هذا الرقم 
                        Trainer assignedTrainer = center.searchTrainer(searchId);
                        if (assignedTrainer != null) {  // في حال وجود الكائن
                            Course course = new Course(coId, coName, duration, assignedTrainer);
                            center.addCourse(course);
                        } else {
                            System.out.println("trainer not found , cannot add course without a valid trainer.");
                        }
                        break;

                    case 4:
                        center.displayStudents();
                        break;

                    case 5:
                        center.displayTrainers();
                        break;

                    case 6:
                        center.displayCourses();
                        break;

                    case 7:
                        System.out.println("\n > Search Student < ");
                        System.out.print("Enter Student ID to search: ");
                        String searchSId = in.nextLine();  // يطلب من المستخدم إدخال الرقم المعرف للطالب المراد البحث عنه
                        Student foundStudent = center.searchStudent(searchSId);  // ثم يندخل الرقم لدالة البحث و نخزن كائن هذا الرقم 
                        if (foundStudent != null) { //في حال وجود الكائن
                            Person p = foundStudent;  // تطبيق البوليمورفيزم
                            System.out.println("Student Found:");
                            p.displayInfo();
                        } else {
                            System.out.println("XXX Student not found XXX");
                        }
                        break;

                    case 8:
                        System.out.println("\n > Search Trainer < ");
                        System.out.print("Enter Trainer ID to search: ");
                        String searchTrId = in.nextLine();
                        Trainer foundTrainer = center.searchTrainer(searchTrId);
                        if (foundTrainer != null) { //في حال وجود الكائن
                            System.out.println("Trainer Found:");
                            foundTrainer.displayInfo();
                        } else {
                            System.out.println("XXX Trainer not found XXX ");
                        }
                        break;

                    case 9:
                        System.out.println("\n > Compare Two Students < ");
                        System.out.print("Enter First Student ID: ");
                        String id1 = in.nextLine();
                        System.out.print("Enter Second Student ID: ");
                        String id2 = in.nextLine();
                        Student s1 = center.searchStudent(id1);
                        Student s2 = center.searchStudent(id2);
                        if (s1 != null && s2 != null) {
                            if (s1.equals(s2)) { // Uses equals() overridden in Student class
                                System.out.println("The two students are equal ");
                            } else {
                                System.out.println("The two students are NOT equal");
                            }
                            System.out.println("Student 1: " + s1);
                            System.out.println("Student 2: " + s2);
                        } else {
                            System.out.println("One or both students not found");
                        }
                        break;

                    case 10:
                        System.out.print("Enter Trainer ID to calculate salary: ");
                        String trainerId = in.nextLine();
                        Trainer tr = center.searchTrainer(trainerId);
                        if (tr != null) {
                            // Uses calculateSalary() from Payable interface
                            System.out.println("Trainer : " + tr.getName());
                            System.out.println("Hourly Rate : " + tr.getHourlyRate());
                            System.out.println("Working Hours : " + tr.getWorkingHours());
                            System.out.println("Total Salary : $" + tr.calculateSalary());
                        } else {
                            System.out.println("XXX Trainer not found XXX");
                        }
                        break;

                    case 11:
                        System.out.println("Exit ... ");
                        in.close();
                        System.exit(0);
                        break;

                    default:
                        System.out.println("Invalid choice , please select a number between 1 and 11.");
                }

            } catch (InputMismatchException e) {
                System.out.println("\n XXXX Invalid Input! Please enter the correct format XXXX");
                in.nextLine(); // تنظيف الذاكرة من الادخال الخاطىء
            }
        }
    }
}