import java.util.ArrayList;
import java.util.List;

/**
 * Service class that manages student operations using an ArrayList
 * and persists changes through FileHandler.
 */
public class StudentService {
    private final List<Student> students;
    private final FileHandler fileHandler;

    public StudentService(FileHandler fileHandler) {
        this.fileHandler = fileHandler;
        this.students = new ArrayList<>(fileHandler.loadStudents());
    }

    /**
     * Adds a new student if the ID is not already taken.
     */
    public boolean addStudent(Student student) {
        if (findStudentById(student.getId()) != null) {
            return false;
        }
        students.add(student);
        fileHandler.saveStudents(students);
        return true;
    }

    /**
     * Returns all students currently in the system.
     */
    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    /**
     * Searches for a student by their unique ID.
     */
    public Student findStudentById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    /**
     * Updates an existing student's details and saves the changes.
     */
    public boolean updateStudent(int id, String name, int age, String email, String course, double marks) {
        Student existing = findStudentById(id);
        if (existing == null) {
            return false;
        }
        existing.setName(name);
        existing.setAge(age);
        existing.setEmail(email);
        existing.setCourse(course);
        existing.setMarks(marks);
        fileHandler.saveStudents(students);
        return true;
    }

    /**
     * Deletes a student by their ID and saves the updated list.
     */
    public boolean deleteStudent(int id) {
        Student existing = findStudentById(id);
        if (existing == null) {
            return false;
        }
        students.remove(existing);
        fileHandler.saveStudents(students);
        return true;
    }

    /**
     * Calculates the average marks of all students.
     */
    public double calculateAverageMarks() {
        if (students.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        for (Student student : students) {
            total += student.getMarks();
        }
        return total / students.size();
    }

    /**
     * Finds the student with the highest marks.
     */
    public Student getTopScorer() {
        if (students.isEmpty()) {
            return null;
        }
        Student top = students.get(0);
        for (Student student : students) {
            if (student.getMarks() > top.getMarks()) {
                top = student;
            }
        }
        return top;
    }
}
