//NAME: samuel maina  REG NO:ct100/g/22138/24
//oop2 cat1 section b 
//question 1(i)

// StudentRecord class
public class StudentRecord {

    // Fields (attributes)
    private String studentID;
    private String name;
    private String course;

    // Constructor
    public StudentRecord(String studentID, String name, String course) {
        this.studentID = studentID;
        this.name = name;
        this.course = course;
    }

    // Method to display student details
    public void displayInfo() {
        System.out.println("Student ID: " + studentID);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
    }

    // Main method to test the class
    public static void main(String[] args) {
        StudentRecord student1 = new StudentRecord("S001", "Sam", "information technology");
        student1.displayInfo();
    }
}


//question 1(ii)
public class StudentRecord {

    String studentID;
    String name;
    String course;

    // Constructor
    public StudentRecord(String studentID, String name, String course) {
        this.studentID = studentID;
        this.name = name;
        this.course = course;
    }

    // Method to display student details
    public void displayInfo() {
        System.out.println("Student ID: " + studentID);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
    }
}


//question 2(i)

public class Vehicle {

    String brand;
    String model;
    int year;

    // Constructor
    public Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    // Method to display vehicle details
    public void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
    }
}


//question 2(ii)
public class Car extends Vehicle {

    String fuelType;

    // Constructor
    public Car(String brand, String model, int year, String fuelType) {
        super(brand, model, year);   // Call parent constructor
        this.fuelType = fuelType;
    }

    // Overriding displayDetails method
    @Override
    public void displayDetails() {
        super.displayDetails();   // Call parent method
        System.out.println("Fuel Type: " + fuelType);}}

        //question 2(iii)
public class Showroom {

    public static void main(String[] args) {

      

        // Prompt user for car details
        System.out.print("Enter Brand: ");
        String brand = input.nextLine();

        System.out.print("Enter Model: ");
        String model = input.nextLine();

        System.out.print("Enter Year: ");
        int year = input.nextInt();
        input.nextLine(); // consume leftover newline

        System.out.print("Enter Fuel Type: ");
        String fuelType = input.nextLine();

        // Instantiate Car object
        Car car = new Car(brand, model, year, fuelType);

        // Display car details
        car.displayDetails();

        input.close();
    }
}