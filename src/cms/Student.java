
package cms;

public class Student extends Person {

    private int studentId;
    private String enrollmentDate;

    // Parameterized Constructor
    public Student(int id, String name, String email,
                   String phone, int studentId, String enrollmentDate) {

        super(id, name, email, phone);

        if (studentId <= 0) {
            throw new IllegalArgumentException("Student ID must be positive.");
        }

        this.studentId = studentId;
        setEnrollmentDate(enrollmentDate);
    }

    // Overloaded Constructor
    public Student(int id, String name, String email,
                   String phone, int studentId) {

        this(id, name, email, phone, studentId, "Not Assigned");
    }

    // Getters
    public int getStudentId() {
        return studentId;
    }

    public String getEnrollmentDate() {
        return enrollmentDate;
    }

    // Setter with Validation
    public void setEnrollmentDate(String enrollmentDate) {
        if (enrollmentDate == null || enrollmentDate.trim().isEmpty()) {
            throw new IllegalArgumentException("Enrollment date cannot be empty.");
        }

        this.enrollmentDate = enrollmentDate.trim();
    }

    // Method Overriding
    @Override
    public void displayDetails() {

        System.out.println("\n---------- STUDENT DETAILS ----------");
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
        System.out.println("Enrollment Date: " + enrollmentDate);
        System.out.println("--------------------------------------");
    }
}
