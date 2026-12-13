
package cms;

public class Faculty extends Person {

    private int facultyId;
    private String specialization;

    // Parameterized Constructor
    public Faculty(int id, String name, String email,
                   String phone, int facultyId, String specialization) {

        super(id, name, email, phone);

        if (facultyId <= 0) {
            throw new IllegalArgumentException("Faculty ID must be positive.");
        }

        this.facultyId = facultyId;
        setSpecialization(specialization);
    }

    // Overloaded Constructor
    public Faculty(int id, String name, String email,
                   String phone, int facultyId) {

        this(id, name, email, phone, facultyId, "Not Specified");
    }

    // Getters
    public int getFacultyId() {
        return facultyId;
    }

    public String getSpecialization() {
        return specialization;
    }

    // Setter with Validation
    public void setSpecialization(String specialization) {

        if (specialization == null || specialization.trim().isEmpty()) {
            throw new IllegalArgumentException("Specialization cannot be empty.");
        }

        this.specialization = specialization.trim();
    }

    // Method Overriding
    @Override
    public void displayDetails() {

        System.out.println("\n---------- FACULTY DETAILS ----------");
        System.out.println("Faculty ID: " + facultyId);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
        System.out.println("Specialization: " + specialization);
        System.out.println("--------------------------------------");
    }
}
