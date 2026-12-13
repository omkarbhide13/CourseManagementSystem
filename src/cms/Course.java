
package cms;

public class Course {

    // Private data members (Encapsulation)
    private int courseId;
    private String courseName;
    private String description;
    private int duration;
    private double fee;
    private int capacity;

    // Parameterized Constructor
    public Course(int courseId, String courseName,
                  String description, int duration,
                  double fee, int capacity) {

        this.courseId = courseId;
        setCourseName(courseName);
        setDescription(description);
        setDuration(duration);
        setFee(fee);
        setCapacity(capacity);
    }

    // Overloaded Constructor
    public Course(int courseId, String courseName,
                  int duration, double fee) {

        this(courseId, courseName, "No description",
             duration, fee, 30);
    }

    // Getters
    public int getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getDescription() {
        return description;
    }

    public int getDuration() {
        return duration;
    }

    public double getFee() {
        return fee;
    }

    public int getCapacity() {
        return capacity;
    }

    // Setters with Validation
    public void setCourseName(String courseName) {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name cannot be empty.");
        }
        this.courseName = courseName.trim();
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDuration(int duration) {
        if (duration <= 0) {
            throw new IllegalArgumentException("Duration must be positive.");
        }
        this.duration = duration;
    }

    public void setFee(double fee) {
        if (fee < 0) {
            throw new IllegalArgumentException("Fee cannot be negative.");
        }
        this.fee = fee;
    }

    public void setCapacity(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive.");
        }
        this.capacity = capacity;
    }

    // Display Course Details
    public void displayDetails() {

        System.out.println("\n---------- COURSE DETAILS ----------");
        System.out.println("Course ID: " + courseId);
        System.out.println("Course Name: " + courseName);
        System.out.println("Description: " + description);
        System.out.println("Duration: " + duration + " months");
        System.out.printf("Fee: Rs. %.2f%n", fee);
        System.out.println("Capacity: " + capacity);
        System.out.println("------------------------------------");
    }
}
