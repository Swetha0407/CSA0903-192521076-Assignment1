
public class Patient {

    public enum Category {
        REGULAR, SENIOR, EMERGENCY
    }

    private static int tokenCounter = 100;

    private final String patientId;
    private final String name;
    private final int age;
    private final Category category;
    private final int tokenNumber;

    public Patient(String patientId, String name, int age, Category category) {

        if (patientId == null || patientId.trim().isEmpty()) {
            throw new IllegalArgumentException("Patient ID cannot be blank.");
        }

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Patient name cannot be blank.");
        }

        if (age < 0 || age > 120) {
            throw new IllegalArgumentException("Age must be between 0 and 120.");
        }

        if (category == null) {
            throw new IllegalArgumentException("Patient category cannot be null.");
        }

        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.category = category;
        this.tokenNumber = ++tokenCounter;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public Category getCategory() {
        return category;
    }

    public int getTokenNumber() {
        return tokenNumber;
    }

    public int getPriority() {

        if (category == Category.EMERGENCY) {
            return 1;
        }

        if (category == Category.SENIOR || age >= 60) {
            return 2;
        }

        return 3;
    }

    public void displayPatient() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Category: " + category);
        System.out.println("Token Number: " + tokenNumber);
        System.out.println("Queue Priority: " + getPriority());
    }
}
