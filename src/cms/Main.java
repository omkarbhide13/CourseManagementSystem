
package cms;

import java.sql.*;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        try (Connection con = DBConnection.getConnection()) {

            System.out.println("======================================");
            System.out.println("       COURSE MANAGEMENT SYSTEM");
            System.out.println("======================================");
            System.out.println("Database connection successful!");
            System.out.println("Database: " + con.getCatalog());

            int choice = -1;

            while (choice != 0) {

                showMenu();

                try {
                    choice = readInt("Enter your choice: ");

                    switch (choice) {

                        // STUDENT OPERATIONS
                        case 1:
                            addStudent(con);
                            break;

                        case 2:
                            viewStudents(con);
                            break;

                        case 10:
                            updateStudent(con);
                            break;

                        case 14:
                            deleteStudent(con);
                            break;

                        // FACULTY OPERATIONS
                        case 3:
                            addFaculty(con);
                            break;

                        case 4:
                            viewFaculty(con);
                            break;

                        case 11:
                            updateFaculty(con);
                            break;

                        case 15:
                            deleteFaculty(con);
                            break;

                        // COURSE OPERATIONS
                        case 5:
                            addCourse(con);
                            break;

                        case 6:
                            viewCourses(con);
                            break;

                        case 12:
                            updateCourse(con);
                            break;

                        case 16:
                            deleteCourse(con);
                            break;

                        // ENROLLMENT OPERATIONS
                        case 7:
                            enrollStudent(con);
                            break;

                        case 8:
                            viewEnrollments(con);
                            break;

                        case 13:
                            updateEnrollment(con);
                            break;

                        case 17:
                            deleteEnrollment(con);
                            break;

                        // FACULTY ASSIGNMENT
                        case 9:
                            assignFaculty(con);
                            break;

                        // OOP DEMONSTRATION
                        case 18:
                            demonstrateOOP();
                            break;

                        case 0:
                            System.out.println("\nThank you for using CMS!");
                            break;

                        default:
                            System.out.println("Invalid choice!");
                    }

                } catch (SQLException e) {
                    System.out.println("Database Error: " + e.getMessage());

                } catch (IllegalArgumentException e) {
                    System.out.println("Input Error: " + e.getMessage());
                }
            }

        } catch (SQLException e) {

            System.out.println("Database connection failed!");
            System.out.println("Error: " + e.getMessage());
        }
    }

    // MAIN MENU
    static void showMenu() {

        System.out.println("\n========== MAIN MENU ==========");

        System.out.println("\n--- STUDENT MANAGEMENT ---");
        System.out.println("1. Add Student");
        System.out.println("2. View Students");
        System.out.println("10. Update Student");
        System.out.println("14. Delete Student");

        System.out.println("\n--- FACULTY MANAGEMENT ---");
        System.out.println("3. Add Faculty");
        System.out.println("4. View Faculty");
        System.out.println("11. Update Faculty");
        System.out.println("15. Delete Faculty");

        System.out.println("\n--- COURSE MANAGEMENT ---");
        System.out.println("5. Add Course");
        System.out.println("6. View Courses");
        System.out.println("12. Update Course");
        System.out.println("16. Delete Course");

        System.out.println("\n--- ENROLLMENT MANAGEMENT ---");
        System.out.println("7. Enroll Student");
        System.out.println("8. View Enrollments");
        System.out.println("13. Update Enrollment");
        System.out.println("17. Delete Enrollment");

        System.out.println("\n--- OTHER OPERATIONS ---");
        System.out.println("9. Assign Faculty to Course");
        System.out.println("18. Demonstrate OOP Concepts");

        System.out.println("\n0. Exit");
        System.out.println("===============================");
    }

    // ================= STUDENT CRUD =================

    // CREATE STUDENT
    static void addStudent(Connection con) throws SQLException {

        System.out.println("\n--- ADD STUDENT ---");

        String name = readText("Enter name: ");
        String email = readText("Enter email: ");
        String phone = readText("Enter phone: ");

        String sql = "INSERT INTO students "
                + "(name, email, phone, enrollment_date) "
                + "VALUES (?, ?, ?, CURDATE())";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, phone);

            ps.executeUpdate();

            System.out.println("Student added successfully!");
        }
    }

    // READ STUDENTS
    static void viewStudents(Connection con) throws SQLException {

        String sql = "SELECT * FROM students ORDER BY student_id";

        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n--- STUDENT RECORDS ---");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Student ID: "
                        + rs.getInt("student_id"));

                System.out.println("Name: "
                        + rs.getString("name"));

                System.out.println("Email: "
                        + rs.getString("email"));

                System.out.println("Phone: "
                        + rs.getString("phone"));

                System.out.println("Enrollment Date: "
                        + rs.getDate("enrollment_date"));

                System.out.println("-------------------------");
            }

            if (!found) {
                System.out.println("No students found.");
            }
        }
    }

    // UPDATE STUDENT
    static void updateStudent(Connection con) throws SQLException {

        System.out.println("\n--- UPDATE STUDENT ---");

        int id = readInt("Enter Student ID: ");

        String name = readText("Enter new name: ");
        String email = readText("Enter new email: ");
        String phone = readText("Enter new phone: ");

        String sql = "UPDATE students SET name=?, email=?, phone=? "
                + "WHERE student_id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, phone);
            ps.setInt(4, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student updated successfully!");
            } else {
                System.out.println("Student not found.");
            }
        }
    }

    // DELETE STUDENT
    static void deleteStudent(Connection con) throws SQLException {

        System.out.println("\n--- DELETE STUDENT ---");

        int id = readInt("Enter Student ID: ");

        if (hasReference(con,
                "SELECT student_id FROM enrollments WHERE student_id=?", id)) {

            System.out.println(
                    "Cannot delete student. Existing enrollments are linked to this student.");
            return;
        }

        if (!confirmDelete()) {
            System.out.println("Deletion cancelled.");
            return;
        }

        String sql = "DELETE FROM students WHERE student_id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            System.out.println(rows > 0
                    ? "Student deleted successfully!"
                    : "Student not found.");
        }
    }

    // ================= FACULTY CRUD =================

    // CREATE FACULTY
    static void addFaculty(Connection con) throws SQLException {

        System.out.println("\n--- ADD FACULTY ---");

        String name = readText("Enter name: ");
        String email = readText("Enter email: ");
        String specialization = readText("Enter specialization: ");

        String sql = "INSERT INTO faculty "
                + "(name, email, specialization) VALUES (?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, specialization);

            ps.executeUpdate();

            System.out.println("Faculty added successfully!");
        }
    }

    // READ FACULTY
    static void viewFaculty(Connection con) throws SQLException {

        String sql = "SELECT * FROM faculty ORDER BY faculty_id";

        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n--- FACULTY RECORDS ---");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Faculty ID: "
                        + rs.getInt("faculty_id"));

                System.out.println("Name: "
                        + rs.getString("name"));

                System.out.println("Email: "
                        + rs.getString("email"));

                System.out.println("Specialization: "
                        + rs.getString("specialization"));

                System.out.println("-------------------------");
            }

            if (!found) {
                System.out.println("No faculty records found.");
            }
        }
    }

    // UPDATE FACULTY
    static void updateFaculty(Connection con) throws SQLException {

        System.out.println("\n--- UPDATE FACULTY ---");

        int id = readInt("Enter Faculty ID: ");

        String name = readText("Enter new name: ");
        String email = readText("Enter new email: ");
        String specialization = readText("Enter new specialization: ");

        String sql = "UPDATE faculty SET name=?, email=?, specialization=? "
                + "WHERE faculty_id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, specialization);
            ps.setInt(4, id);

            int rows = ps.executeUpdate();

            System.out.println(rows > 0
                    ? "Faculty updated successfully!"
                    : "Faculty not found.");
        }
    }

    // DELETE FACULTY
    static void deleteFaculty(Connection con) throws SQLException {

        System.out.println("\n--- DELETE FACULTY ---");

        int id = readInt("Enter Faculty ID: ");

        if (hasReference(con,
                "SELECT faculty_id FROM course_faculty WHERE faculty_id=?", id)) {

            System.out.println(
                    "Cannot delete faculty. Faculty is assigned to existing courses.");
            return;
        }

        if (!confirmDelete()) {
            System.out.println("Deletion cancelled.");
            return;
        }

        String sql = "DELETE FROM faculty WHERE faculty_id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            System.out.println(rows > 0
                    ? "Faculty deleted successfully!"
                    : "Faculty not found.");
        }
    }

    // ================= COURSE CRUD =================

    // CREATE COURSE
    static void addCourse(Connection con) throws SQLException {

        System.out.println("\n--- ADD COURSE ---");

        String name = readText("Enter course name: ");
        String description = readText("Enter description: ");

        int duration = readPositiveInt("Enter duration (months): ");
        double fee = readNonNegativeDouble("Enter fee: ");
        int capacity = readPositiveInt("Enter capacity: ");

        String sql = "INSERT INTO courses "
                + "(course_name, description, duration, fee, capacity) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, description);
            ps.setInt(3, duration);
            ps.setDouble(4, fee);
            ps.setInt(5, capacity);

            ps.executeUpdate();

            System.out.println("Course added successfully!");
        }
    }

    // READ COURSES
    static void viewCourses(Connection con) throws SQLException {

        String sql = "SELECT * FROM courses ORDER BY course_id";

        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n--- COURSE RECORDS ---");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Course ID: "
                        + rs.getInt("course_id"));

                System.out.println("Course Name: "
                        + rs.getString("course_name"));

                System.out.println("Description: "
                        + rs.getString("description"));

                System.out.println("Duration: "
                        + rs.getInt("duration") + " months");

                System.out.println("Fee: Rs. "
                        + rs.getDouble("fee"));

                System.out.println("Capacity: "
                        + rs.getInt("capacity"));

                System.out.println("-------------------------");
            }

            if (!found) {
                System.out.println("No courses found.");
            }
        }
    }

    // UPDATE COURSE
    static void updateCourse(Connection con) throws SQLException {

        System.out.println("\n--- UPDATE COURSE ---");

        int id = readInt("Enter Course ID: ");

        String name = readText("Enter new course name: ");
        String description = readText("Enter new description: ");

        int duration = readPositiveInt("Enter new duration: ");
        double fee = readNonNegativeDouble("Enter new fee: ");
        int capacity = readPositiveInt("Enter new capacity: ");

        String sql = "UPDATE courses SET course_name=?, description=?, "
                + "duration=?, fee=?, capacity=? WHERE course_id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, description);
            ps.setInt(3, duration);
            ps.setDouble(4, fee);
            ps.setInt(5, capacity);
            ps.setInt(6, id);

            int rows = ps.executeUpdate();

            System.out.println(rows > 0
                    ? "Course updated successfully!"
                    : "Course not found.");
        }
    }

    // DELETE COURSE
    static void deleteCourse(Connection con) throws SQLException {

        System.out.println("\n--- DELETE COURSE ---");

        int id = readInt("Enter Course ID: ");

        if (hasReference(con,
                "SELECT course_id FROM enrollments WHERE course_id=?", id)) {

            System.out.println(
                    "Cannot delete course. Existing enrollments are linked to this course.");
            return;
        }

        if (hasReference(con,
                "SELECT course_id FROM course_faculty WHERE course_id=?", id)) {

            System.out.println(
                    "Cannot delete course. Faculty assignments are linked to this course.");
            return;
        }

        if (!confirmDelete()) {
            System.out.println("Deletion cancelled.");
            return;
        }

        String sql = "DELETE FROM courses WHERE course_id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            System.out.println(rows > 0
                    ? "Course deleted successfully!"
                    : "Course not found.");
        }
    }

    // ================= ENROLLMENT CRUD =================

    // CREATE ENROLLMENT
    static void enrollStudent(Connection con) throws SQLException {

        System.out.println("\n--- STUDENT ENROLLMENT ---");

        int studentId = readPositiveInt("Enter student ID: ");
        int courseId = readPositiveInt("Enter course ID: ");

        if (!recordExists(con,
                "SELECT student_id FROM students WHERE student_id=?", studentId)) {

            System.out.println("Student does not exist.");
            return;
        }

        if (!recordExists(con,
                "SELECT course_id FROM courses WHERE course_id=?", courseId)) {

            System.out.println("Course does not exist.");
            return;
        }

        String duplicateSQL = "SELECT enrollment_id FROM enrollments "
                + "WHERE student_id=? AND course_id=?";

        try (PreparedStatement ps = con.prepareStatement(duplicateSQL)) {

            ps.setInt(1, studentId);
            ps.setInt(2, courseId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println("Student is already enrolled in this course.");
                    return;
                }
            }
        }

        String capacitySQL = "SELECT capacity FROM courses WHERE course_id=?";

        try (PreparedStatement ps = con.prepareStatement(capacitySQL)) {

            ps.setInt(1, courseId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    int capacity = rs.getInt("capacity");

                    String countSQL = "SELECT COUNT(*) AS total FROM enrollments "
                            + "WHERE course_id=? AND status='Active'";

                    try (PreparedStatement countPS = con.prepareStatement(countSQL)) {

                        countPS.setInt(1, courseId);

                        try (ResultSet countRS = countPS.executeQuery()) {

                            countRS.next();

                            if (countRS.getInt("total") >= capacity) {
                                System.out.println("Course capacity is full.");
                                return;
                            }
                        }
                    }
                }
            }
        }

        String sql = "INSERT INTO enrollments "
                + "(student_id, course_id, enrollment_date, status) "
                + "VALUES (?, ?, CURDATE(), 'Active')";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ps.setInt(2, courseId);

            ps.executeUpdate();

            System.out.println("Student enrolled successfully!");
        }
    }

    // READ ENROLLMENTS
    static void viewEnrollments(Connection con) throws SQLException {

        String sql = "SELECT e.enrollment_id, s.name AS student_name, "
                + "c.course_name, e.enrollment_date, e.status "
                + "FROM enrollments e "
                + "JOIN students s ON e.student_id=s.student_id "
                + "JOIN courses c ON e.course_id=c.course_id "
                + "ORDER BY e.enrollment_id";

        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n--- ENROLLMENT RECORDS ---");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Enrollment ID: "
                        + rs.getInt("enrollment_id"));

                System.out.println("Student: "
                        + rs.getString("student_name"));

                System.out.println("Course: "
                        + rs.getString("course_name"));

                System.out.println("Date: "
                        + rs.getDate("enrollment_date"));

                System.out.println("Status: "
                        + rs.getString("status"));

                System.out.println("-------------------------");
            }

            if (!found) {
                System.out.println("No enrollments found.");
            }
        }
    }

    // UPDATE ENROLLMENT
    static void updateEnrollment(Connection con) throws SQLException {

        System.out.println("\n--- UPDATE ENROLLMENT ---");

        int id = readPositiveInt("Enter Enrollment ID: ");

        String status = readText(
                "Enter new status (Active/Completed/Cancelled): ");

        if (!status.equalsIgnoreCase("Active")
                && !status.equalsIgnoreCase("Completed")
                && !status.equalsIgnoreCase("Cancelled")) {

            System.out.println("Invalid status.");
            return;
        }

        String sql = "UPDATE enrollments SET status=? WHERE enrollment_id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            System.out.println(rows > 0
                    ? "Enrollment updated successfully!"
                    : "Enrollment not found.");
        }
    }

    // DELETE ENROLLMENT
    static void deleteEnrollment(Connection con) throws SQLException {

        System.out.println("\n--- DELETE ENROLLMENT ---");

        int id = readPositiveInt("Enter Enrollment ID: ");

        if (!confirmDelete()) {
            System.out.println("Deletion cancelled.");
            return;
        }

        String sql = "DELETE FROM enrollments WHERE enrollment_id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            System.out.println(rows > 0
                    ? "Enrollment deleted successfully!"
                    : "Enrollment not found.");
        }
    }

    // ================= FACULTY ASSIGNMENT =================

    static void assignFaculty(Connection con) throws SQLException {

        System.out.println("\n--- FACULTY ASSIGNMENT ---");

        int courseId = readPositiveInt("Enter course ID: ");
        int facultyId = readPositiveInt("Enter faculty ID: ");

        if (!recordExists(con,
                "SELECT course_id FROM courses WHERE course_id=?", courseId)) {

            System.out.println("Course does not exist.");
            return;
        }

        if (!recordExists(con,
                "SELECT faculty_id FROM faculty WHERE faculty_id=?", facultyId)) {

            System.out.println("Faculty does not exist.");
            return;
        }

        String sql = "INSERT INTO course_faculty (course_id, faculty_id) "
                + "VALUES (?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, courseId);
            ps.setInt(2, facultyId);

            ps.executeUpdate();

            System.out.println("Faculty assigned successfully!");
        }
    }

    // ================= OOP DEMONSTRATION =================

    static void demonstrateOOP() {

        System.out.println("\n--- OOP DEMONSTRATION ---");

        Person student = new Student(
                1, "Demo Student", "student@example.com",
                "9999999999", 1, "2026-12-13");

        Person faculty = new Faculty(
                2, "Demo Faculty", "faculty@example.com",
                "8888888888", 1, "Core Java");

        System.out.println("\nStudent Object:");
        student.displayDetails();

        System.out.println("\nFaculty Object:");
        faculty.displayDetails();

        System.out.println("\nAbstraction: Person is an abstract class.");
        System.out.println("Inheritance: Student and Faculty extend Person.");
        System.out.println("Polymorphism: displayDetails() is overridden.");
    }

    // ================= HELPER METHODS =================

    // Check whether a referenced record exists
    static boolean hasReference(Connection con, String sql, int id)
            throws SQLException {

        return recordExists(con, sql, id);
    }

    static boolean recordExists(Connection con, String sql, int id)
            throws SQLException {

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    // Confirm deletion
    static boolean confirmDelete() {

        System.out.print("Are you sure? (Y/N): ");

        String answer = sc.nextLine();

        return answer.equalsIgnoreCase("Y");
    }

    // Read text
    static String readText(String message) {

        System.out.print(message);

        String value = sc.nextLine().trim();

        if (value.isEmpty()) {
            throw new IllegalArgumentException("Field cannot be empty.");
        }

        return value;
    }

    // Read integer
    static int readInt(String message) {

        System.out.print(message);

        try {
            return Integer.parseInt(sc.nextLine().trim());

        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Enter a valid integer.");
        }
    }

    // Read positive integer
    static int readPositiveInt(String message) {

        int value = readInt(message);

        if (value <= 0) {
            throw new IllegalArgumentException(
                    "Value must be greater than zero.");
        }

        return value;
    }

    // Read non-negative decimal
    static double readNonNegativeDouble(String message) {

        System.out.print(message);

        try {

            double value = Double.parseDouble(sc.nextLine().trim());

            if (!Double.isFinite(value) || value < 0) {
                throw new IllegalArgumentException(
                        "Enter a valid non-negative amount.");
            }

            return value;

        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Enter a valid amount.");
        }
    }
}
