
import java.util.Objects;

class Patient {
    protected String patientId;
    protected String name;
    protected int age;

    Patient(String patientId, String name, int age) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
    }

    // Method overriding
    int calculatePriority() {
        return age >= 60 ? 2 : 3;
    }

    // Method overloading - compile-time polymorphism
    void displayDetails() {
        System.out.println("Patient: " + name);
    }

    void displayDetails(boolean showId) {
        System.out.println("Patient: " + name);

        if (showId) {
            System.out.println("Patient ID: " + patientId);
        }
    }

    // Final method cannot be overridden
    final void displayPatientCategory() {
        System.out.println("Patient category information");
    }

    // Comparing patients using their unique IDs
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Patient)) {
            return false;
        }

        Patient other = (Patient) obj;
        return Objects.equals(patientId, other.patientId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(patientId);
    }
}

class WalkInPatient extends Patient {

    WalkInPatient(String id, String name, int age) {
        super(id, name, age);
    }

    @Override
    int calculatePriority() {
        return super.calculatePriority();
    }
}

class AppointmentPatient extends Patient {

    AppointmentPatient(String id, String name, int age) {
        super(id, name, age);
    }

    @Override
    int calculatePriority() {
        return super.calculatePriority();
    }
}

class EmergencyPatient extends Patient {

    EmergencyPatient(String id, String name, int age) {
        super(id, name, age);
    }

    @Override
    int calculatePriority() {
        return 1;
    }
}

public class HealthCentrePolymorphismDemo {

    public static void main(String[] args) {

        // Compile-time polymorphism
        System.out.println("METHOD OVERLOADING");

        Patient p1 = new Patient("P101", "Arun", 35);

        p1.displayDetails();
        p1.displayDetails(true);

        // Runtime polymorphism
        System.out.println("\nRUNTIME POLYMORPHISM");

        Patient[] patients = {
            new WalkInPatient("P102", "Priya", 65),
            new AppointmentPatient("P103", "Kumar", 45),
            new EmergencyPatient("P104", "Divya", 30)
        };

        for (Patient p : patients) {
            System.out.println(
                p.name + " - Priority: " + p.calculatePriority()
            );
        }

        // Demonstrating equals() and hashCode()
        System.out.println("\nOBJECT METHOD DEMONSTRATION");

        Patient p2 = new Patient("P101", "Arun Kumar", 40);

        System.out.println("p1 equals p2: " + p1.equals(p2));

        System.out.println(
            "Same hash code: " +
            (p1.hashCode() == p2.hashCode())
        );

        p1.displayPatientCategory();
    }
}
