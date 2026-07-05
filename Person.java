package finalproject;

public abstract class Person {

    private String id;
    private String name;
    private int age;


    // Default Constructor
    public Person() {
        this.id = "";
        this.name = "";
        this.age = 0;
    }

    // Parameterized Constructor
    public Person(String id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    //Getters and Setters

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    //Abstract Method
    public abstract void displayInfo();
    
}