import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Create objects
        Person student = new Student("John", 20, "High School");
        Person teacher = new Teacher("Mr. Smith", 45, "Math");

        // Store objects in ArrayList of Parent type
        ArrayList<Person> people = new ArrayList<>();
        people.add(student);
        people.add(teacher);

        // Demonstrating polymorphism
        for (Person p : people) {
            System.out.println(p.getName()); // Polymorphic behavior, different outputs
        }
    }
}
