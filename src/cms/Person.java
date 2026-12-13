
package cms;

public abstract class Person {

    // Common properties (Encapsulation)
    protected int id;
    protected String name;
    protected String email;
    protected String phone;

    // Constructor
    public Person(int id, String name, String email, String phone) {

        this.id = id;
        setName(name);
        setEmail(email);
        setPhone(phone);
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    // Setters with Validation
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Invalid email address.");
        }
        this.email = email.trim();
    }

    public void setPhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            throw new IllegalArgumentException("Phone number cannot be empty.");
        }
        this.phone = phone.trim();
    }

    // Abstract Method
    public abstract void displayDetails();

}
