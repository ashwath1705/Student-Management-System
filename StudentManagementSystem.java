import java.sql.SQLException;
import java.util.Scanner;

public class StudentManagementSystem {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentDAO studentDAO = new StudentDAO();

    public static void main(String[] args) {
        // Check database connectivity before showing the menu.
        try (java.sql.Connection ignored = DBConnection.getConnection()) {
            System.out.println("Connected to MySQL successfully.");
        } catch (SQLException e) {
            System.out.println("Database connection failed: " + e.getMessage());
            System.out.println("Check MySQL, database/schema setup, credentials and JDBC driver.");
            return;
        }

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            try {
                switch (choice) {
                    case 1:
                        addStudent();
                        break;
                    case 2:
                        studentDAO.viewAllStudents();
                        break;
                    case 3:
                        studentDAO.searchStudent(readInt("Enter student ID: "));
                        break;
                    case 4:
                        updateStudent();
                        break;
                    case 5:
                        studentDAO.deleteStudent(readInt("Enter student ID: "));
                        break;
                    case 6:
                        running = false;
                        System.out.println("Thank you for using the application.");
                        break;
                    default:
                        System.out.println("Choose a number from 1 to 6.");
                }
            } catch (SQLException e) {
                System.out.println("Database operation failed: " + e.getMessage());
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n===== JAVA + MYSQL STUDENT MANAGEMENT =====");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
    }

    private static void addStudent() throws SQLException {
        String name = readText("Enter name: ");
        String email = readText("Enter email: ");
        String department = readText("Enter department: ");
        double marks = readMarks("Enter marks (0-100): ");
        studentDAO.addStudent(name, email, department, marks);
    }

    private static void updateStudent() throws SQLException {
        int id = readInt("Enter student ID to update: ");
        String name = readText("Enter new name: ");
        String email = readText("Enter new email: ");
        String department = readText("Enter new department: ");
        double marks = readMarks("Enter new marks (0-100): ");
        studentDAO.updateStudent(id, name, email, department, marks);
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readMarks(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(scanner.nextLine().trim());
                if (Double.isFinite(value) && value >= 0 && value <= 100) {
                    return value;
                }
                System.out.println("Marks must be between 0 and 100.");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("This field cannot be empty.");
        }
    }
}
