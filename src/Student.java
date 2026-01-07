// Child class inheriting from Person
class Student extends Person {
    private String school;

    // Constructor for Student
    public Student(String name, int age, String school) {
        setName(name); // Call parent setter for validation
        setAge(age); // Call parent setter for validation
        this.school = school;
    }

    // Getter and setter for school
    public String getSchool() {
        return school;
    }

    public void setSchool(String school) {
        this.school = school;
    }

    // Method overriding
    @Override
    public String getName() {
        return "Student: " + super.getName();
    }
}

// Another child class
class Teacher extends Person {
    private String subject;

    public Teacher(String name, int age, String subject) {
        setName(name);
        setAge(age);
        this.subject = subject;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    // Method overriding
    @Override
    public String getName() {
        return "Teacher: " + super.getName();
    }
}
