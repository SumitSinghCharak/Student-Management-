import java.util.List;
import java.util.Scanner;

/**
 * Entry point for the console-based Student Management System.
 */
public class Main {
    private static final String DATA_FILE = "data/students.csv";

    public static void main(String[] args) {
        FileHandler fileHandler = new FileHandler(DATA_FILE);
        StudentService service = new StudentService(fileHandler);
        Scanner scanner = new Scanner(System.in);

        System.out.println("==========================================");
        System.out.println("   Welcome to Student Management System   ");
        System.out.println("==========================================");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt(scanner, "Enter your choice (1-7): ");

            switch (choice) {
                case 1:
                    handleAddStudent(scanner, service);
                    break;
                case 2:
                    handleViewAllStudents(service);
                    break;
                case 3:
                    handleSearchStudent(scanner, service);
                    break;
                case 4:
                    handleUpdateStudent(scanner, service);
                    break;
                case 5:
                    handleDeleteStudent(scanner, service);
                    break;
                case 6:
                    handleCalculateResults(service);
                    break;
                case 7:
                    System.out.println("Exiting Student Management System. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please select an option between 1 and 7.");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Calculate Results");
        System.out.println("7. Exit");
    }

    private static void handleAddStudent(Scanner scanner, StudentService service) {
        System.out.println("\n--- Add New Student ---");
        int id = readPositiveInt(scanner, "Enter Student ID: ");

        if (service.findStudentById(id) != null) {
            System.out.println("Error: A student with ID " + id + " already exists.");
            return;
        }

        String name = readNonEmptyString(scanner, "Enter Name: ");
        int age = readValidAge(scanner, "Enter Age (16-100): ");
        String email = readValidEmail(scanner, "Enter Email: ");
        String course = readNonEmptyString(scanner, "Enter Course: ");
        double marks = readValidMarks(scanner, "Enter Marks (0-100): ");

        Student student = new Student(id, name, age, email, course, marks);
        if (service.addStudent(student)) {
            System.out.println("Student added successfully!");
        } else {
            System.out.println("Failed to add student.");
        }
    }

    private static void handleViewAllStudents(StudentService service) {
        System.out.println("\n--- All Students ---");
        List<Student> students = service.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.printf("%-6s %-20s %-5s %-25s %-15s %-8s %-6s%n",
                "ID", "Name", "Age", "Email", "Course", "Marks", "Grade");
        System.out.println("-----------------------------------------------------------------------------------------");
        for (Student s : students) {
            System.out.printf("%-6d %-20s %-5d %-25s %-15s %-8.2f %-6s%n",
                    s.getId(), s.getName(), s.getAge(), s.getEmail(), s.getCourse(), s.getMarks(), s.getGrade());
        }
    }

    private static void handleSearchStudent(Scanner scanner, StudentService service) {
        System.out.println("\n--- Search Student ---");
        int id = readPositiveInt(scanner, "Enter Student ID to search: ");
        Student student = service.findStudentById(id);

        if (student == null) {
            System.out.println("No student found with ID " + id + ".");
        } else {
            System.out.println("Student Found:");
            System.out.println(student);
        }
    }

    private static void handleUpdateStudent(Scanner scanner, StudentService service) {
        System.out.println("\n--- Update Student ---");
        int id = readPositiveInt(scanner, "Enter Student ID to update: ");
        Student existing = service.findStudentById(id);

        if (existing == null) {
            System.out.println("No student found with ID " + id + ".");
            return;
        }

        System.out.println("Current Details: " + existing);
        String name = readNonEmptyString(scanner, "Enter New Name: ");
        int age = readValidAge(scanner, "Enter New Age (16-100): ");
        String email = readValidEmail(scanner, "Enter New Email: ");
        String course = readNonEmptyString(scanner, "Enter New Course: ");
        double marks = readValidMarks(scanner, "Enter New Marks (0-100): ");

        if (service.updateStudent(id, name, age, email, course, marks)) {
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Failed to update student.");
        }
    }

    private static void handleDeleteStudent(Scanner scanner, StudentService service) {
        System.out.println("\n--- Delete Student ---");
        int id = readPositiveInt(scanner, "Enter Student ID to delete: ");

        if (service.deleteStudent(id)) {
            System.out.println("Student with ID " + id + " deleted successfully.");
        } else {
            System.out.println("No student found with ID " + id + ".");
        }
    }

    private static void handleCalculateResults(StudentService service) {
        System.out.println("\n--- Class Results Summary ---");
        List<Student> students = service.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No student records available to calculate results.");
            return;
        }

        double average = service.calculateAverageMarks();
        Student topScorer = service.getTopScorer();

        System.out.printf("Total Students : %d%n", students.size());
        System.out.printf("Average Marks  : %.2f%n", average);
        if (topScorer != null) {
            System.out.printf("Top Scorer     : %s (ID: %d, Marks: %.2f, Grade: %s)%n",
                    topScorer.getName(), topScorer.getId(), topScorer.getMarks(), topScorer.getGrade());
        }

        System.out.println("\nIndividual Grades:");
        for (Student s : students) {
            System.out.printf("- %s (ID: %d): %.2f -> Grade %s%n",
                    s.getName(), s.getId(), s.getMarks(), s.getGrade());
        }
    }

    // --- Input Validation Helpers ---

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
            }
        }
    }

    private static int readPositiveInt(Scanner scanner, String prompt) {
        while (true) {
            int value = readInt(scanner, prompt);
            if (value > 0) {
                return value;
            }
            System.out.println("Please enter a positive number greater than 0.");
        }
    }

    private static int readValidAge(Scanner scanner, String prompt) {
        while (true) {
            int age = readInt(scanner, prompt);
            if (age >= 16 && age <= 100) {
                return age;
            }
            System.out.println("Age must be between 16 and 100.");
        }
    }

    private static double readValidMarks(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                double marks = Double.parseDouble(input);
                if (marks >= 0 && marks <= 100) {
                    return marks;
                }
                System.out.println("Marks must be between 0 and 100.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }

    private static String readNonEmptyString(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Input cannot be empty. Please try again.");
        }
    }

    private static String readValidEmail(Scanner scanner, String prompt) {
        while (true) {
            String email = readNonEmptyString(scanner, prompt);
            if (email.contains("@") && email.contains(".")) {
                return email;
            }
            System.out.println("Invalid email format. Please include '@' and '.'.");
        }
    }
}
