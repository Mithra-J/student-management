public class Student {
    private final int id;
    private final String name;
    private final String email;
    private final int age;
    private final String course;

    public Student(int id, String name, String email, int age, String course) {
        this.id = id;
        this.name = requireText(name, "Name");
        this.email = requireText(email, "Email");
        this.course = requireText(course, "Course");
        if (!this.email.matches("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$")) {
            throw new IllegalArgumentException("Invalid email format.");
        }
        if (age < 5 || age > 100) {
            throw new IllegalArgumentException("Age must be between 5 and 100.");
        }
        this.age = age;
    }

    private static String requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " cannot be empty.");
        }
        if (value.trim().length() > 100) {
            throw new IllegalArgumentException(field + " is limited to 100 characters.");
        }
        return value.trim();
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public int getAge() { return age; }
    public String getCourse() { return course; }

    @Override
    public String toString() {
        return String.format("ID: %d | %s | %s | Age: %d | %s", id, name, email, age, course);
    }
}
