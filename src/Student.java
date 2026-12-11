/**
 * Base class representing a person.
 * Demonstrates Inheritance and Polymorphism when extended by Student.
 */
class Person {
    private String name;
    private int age;
    private String email;

    public Person(String name, int age, String email) {
        this.name = name;
        this.age = age;
        this.email = email;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRole() {
        return "Person";
    }
}

/**
 * Represents a Student entity in the Student Management System.
 * Extends Person and demonstrates Encapsulation, Inheritance, and Polymorphism.
 */
public class Student extends Person {
    private int id;
    private String course;
    private double marks;

    public Student(int id, String name, int age, String email, String course, double marks) {
        super(name, age, email);
        this.id = id;
        this.course = course;
        this.marks = marks;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    /**
     * Calculates the letter grade based on the student's marks.
     */
    public String getGrade() {
        if (marks >= 90) {
            return "A+";
        } else if (marks >= 80) {
            return "A";
        } else if (marks >= 70) {
            return "B";
        } else if (marks >= 60) {
            return "C";
        } else if (marks >= 50) {
            return "D";
        } else {
            return "F";
        }
    }

    @Override
    public String getRole() {
        return "Student";
    }

    /**
     * Converts the student object into a CSV-formatted string.
     */
    public String toCsvRow() {
        return id + "," + escapeCsv(getName()) + "," + getAge() + ","
                + escapeCsv(getEmail()) + "," + escapeCsv(course) + "," + marks;
    }

    private String escapeCsv(String value) {
        if (value == null) {
            return "";
        }
        return value.replace(",", " ");
    }

    /**
     * Parses a CSV line into a Student object.
     * Returns null if the line is invalid.
     */
    public static Student fromCsvRow(String csvLine) {
        if (csvLine == null || csvLine.trim().isEmpty()) {
            return null;
        }
        String[] parts = csvLine.split(",");
        if (parts.length != 6) {
            return null;
        }
        try {
            int id = Integer.parseInt(parts[0].trim());
            String name = parts[1].trim();
            int age = Integer.parseInt(parts[2].trim());
            String email = parts[3].trim();
            String course = parts[4].trim();
            double marks = Double.parseDouble(parts[5].trim());
            return new Student(id, name, age, email, course, marks);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Age: %d | Email: %s | Course: %s | Marks: %.2f | Grade: %s",
                id, getName(), getAge(), getEmail(), course, marks, getGrade());
    }
}
