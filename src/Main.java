import java.util.ArrayList;
import java.util.Collections;

// ============================================
// Interface Payable
// ============================================
interface Payable {
    double getPaymentAmount();
}

// ============================================
// Class Person (Parent)
// ============================================
class Person implements Payable, Comparable<Person> {
    // Static variable for automatic ID generation
    private static int idCounter = 0;

    // Fields
    private int id;
    private String name;
    private String surname;

    // Default constructor
    public Person() {
        this.id = ++idCounter;
        this.name = "";
        this.surname = "";
    }

    // Parametrized constructor
    public Person(String name, String surname) {
        this.id = ++idCounter;
        this.name = name;
        this.surname = surname;
    }

    // Getters and setters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    // toString method
    @Override
    public String toString() {
        return id + ". " + name + " " + surname;
    }

    // getPosition method - returns position or "Student"
    public String getPosition() {
        return "Student";
    }

    // Implementation of Payable interface
    @Override
    public double getPaymentAmount() {
        return 0.0;
    }

    // Implementation of Comparable interface - compare by payment amount
    @Override
    public int compareTo(Person other) {
        return Double.compare(this.getPaymentAmount(), other.getPaymentAmount());
    }
}

// ============================================
// Class Employee (inherits from Person)
// ============================================
class Employee extends Person {
    // Additional fields
    private String position;
    private double salary;

    // Default constructor
    public Employee() {
        super();
        this.position = "";
        this.salary = 0.0;
    }

    // Parametrized constructor (4 arguments)
    public Employee(String name, String surname, String position, double salary) {
        super(name, surname);
        this.position = position;
        this.salary = salary;
    }

    // Getters and setters
    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    // Override toString method
    @Override
    public String toString() {
        return "Employee: " + super.toString();
    }

    // Implementation of Payable - returns salary
    @Override
    public double getPaymentAmount() {
        return salary;
    }
}

// ============================================
// Class Student (inherits from Person)
// ============================================
class Student extends Person {
    // Stipend constant
    private static final double STIPEND = 36660.00;

    // Additional field
    private double gpa;

    // Default constructor
    public Student() {
        super();
        this.gpa = 0.0;
    }

    // Parametrized constructor (3 arguments)
    public Student(String name, String surname, double gpa) {
        super(name, surname);
        this.gpa = gpa;
    }

    // Getters and setters
    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    // Override toString method
    @Override
    public String toString() {
        return "Student: " + super.toString();
    }

    // Implementation of Payable - returns stipend if GPA > 2.67
    @Override
    public double getPaymentAmount() {
        if (gpa > 2.67) {
            return STIPEND;
        }
        return 0.0;
    }
}

// ============================================
// Main class
// ============================================
public class Main {

    public static void main(String[] args) {
        // Create employees
        Employee emp1 = new Employee("Georges", "St-Pierre", "MMA Fighter/Coach", 75000.00);
        Employee emp2 = new Employee("Freddie", "Mercury", "Musician", 120000.00);

        // Create students
        Student stud1 = new Student("Joan", "García", 2.3);      // No stipend
        Student stud2 = new Student("Heath", "Ledger", 3.7);     // With stipend

        // Create ArrayList of all people
        ArrayList<Person> people = new ArrayList<>();
        people.add(emp1);
        people.add(emp2);
        people.add(stud1);
        people.add(stud2);

        // Sort by payment amount
        Collections.sort(people);

        // Print data
        printData(people);
    }

    // Method to print data
    public static void printData(Iterable<Person> people) {
        for (Person person : people) {
            System.out.printf("%s earns %.2f tenge%n",
                    person.toString(),
                    person.getPaymentAmount());
        }
    }
}