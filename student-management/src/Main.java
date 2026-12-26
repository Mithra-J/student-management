import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner in = new Scanner(System.in);
    private static final StudentDAO dao = new StudentDAO();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1.Add  2.View all  3.Update  4.Delete  5.Search by ID  0.Exit");
            String choice = read("Choice: ");
            try {
                switch (choice) {
                    case "1" -> add();
                    case "2" -> viewAll();
                    case "3" -> update();
                    case "4" -> delete();
                    case "5" -> search();
                    case "0" -> { return; }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Input error: " + e.getMessage());
            } catch (SQLIntegrityConstraintViolationException e) {
                System.out.println("Rejected: that email may already exist.");
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            }
        }
    }

    private static void add() throws SQLException {
        int id = dao.add(readStudent(0));
        System.out.println("Student added with ID " + id);
    }

    private static void viewAll() throws SQLException {
        List<Student> students = dao.findAll();
        if (students.isEmpty()) System.out.println("No records found.");
        else students.forEach(System.out::println);
    }

    private static void update() throws SQLException {
        int id = readInt("ID to update: ");
        if (dao.findById(id).isEmpty()) {
            System.out.println("Student not found.");
            return;
        }
        System.out.println(dao.update(readStudent(id)) ? "Updated." : "Student not found.");
    }

    private static void delete() throws SQLException {
        int id = readInt("ID to delete: ");
        if (!read("Confirm delete (y/n): ").equalsIgnoreCase("y")) return;
        System.out.println(dao.delete(id) ? "Deleted." : "Student not found.");
    }

    private static void search() throws SQLException {
        int id = readInt("ID: ");
        dao.findById(id).ifPresentOrElse(System.out::println,
                () -> System.out.println("Student not found."));
    }

    private static Student readStudent(int id) {
        return new Student(id, read("Name: "), read("Email: "),
                readInt("Age: "), read("Course: "));
    }

    private static String read(String prompt) {
        System.out.print(prompt);
        if (!in.hasNextLine()) System.exit(0);
        return in.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(read(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }
}
