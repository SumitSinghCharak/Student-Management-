import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles reading from and writing to the CSV file for data persistence.
 */
public class FileHandler {
    private static final String CSV_HEADER = "ID,Name,Age,Email,Course,Marks";
    private final String filePath;

    public FileHandler(String filePath) {
        this.filePath = filePath;
    }

    /**
     * Loads all valid student records from the CSV file.
     * Creates the parent directory and file if they do not exist.
     */
    public List<Student> loadStudents() {
        List<Student> students = new ArrayList<>();
        File file = new File(filePath);

        if (!file.exists()) {
            ensureFileExists(file);
            return students;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            boolean isFirstLine = true;

            while ((line = reader.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false;
                    // Skip header row if present
                    if (line.trim().equalsIgnoreCase(CSV_HEADER)) {
                        continue;
                    }
                }
                Student student = Student.fromCsvRow(line);
                if (student != null) {
                    students.add(student);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading from file: " + e.getMessage());
        }

        return students;
    }

    /**
     * Saves the complete list of students to the CSV file, overwriting previous content.
     */
    public void saveStudents(List<Student> students) {
        File file = new File(filePath);
        ensureFileExists(file);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write(CSV_HEADER);
            writer.newLine();

            for (Student student : students) {
                writer.write(student.toCsvRow());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    private void ensureFileExists(File file) {
        File parentDir = file.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            parentDir.mkdirs();
        }
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                System.out.println("Could not create data file: " + e.getMessage());
            }
        }
    }
}
