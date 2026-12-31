
interface Notifiable {

    void notifyPatient();

    // Default interface method
    default void displayNotificationStatus() {
        System.out.println("Notification service is active.");
    }
}

interface QueueEligible {

    int calculatePriority();

    // Default interface method
    default void displayQueueStatus() {
        System.out.println("Patient is registered in the waiting queue.");
    }

    // Static interface method
    static boolean isValidPriority(int priority) {
        return priority >= 1 && priority <= 3;
    }
}

// Abstract class
abstract class Patient implements Notifiable, QueueEligible {

    protected String patientId;
    protected String name;
    protected int age;

    Patient(String patientId, String name, int age) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
    }

    // Abstract method
    abstract void displayPatientType();

    // Concrete method
    void displayDetails() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class WalkInPatient extends Patient {

    WalkInPatient(String id, String name, int age) {
        super(id, name, age);
    }

    @Override
    void displayPatientType() {
        System.out.println("Category: Walk-in Patient");
    }

    @Override
    public void notifyPatient() {
        System.out.println("Walk-in patient notified.");
    }

    @Override
    public int calculatePriority() {
        return age >= 60 ? 2 : 3;
    }
}

class AppointmentPatient extends Patient {

    String appointmentTime;

    AppointmentPatient(String id, String name,
                       int age, String appointmentTime) {
        super(id, name, age);
        this.appointmentTime = appointmentTime;
    }

    @Override
    void displayPatientType() {
        System.out.println("Category: Appointment Patient");
    }

    @Override
    public void notifyPatient() {
        System.out.println("Appointment reminder sent to patient.");
    }

    @Override
    public int calculatePriority() {
        return age >= 60 ? 2 : 3;
    }

    void displayAppointmentTime() {
        System.out.println("Appointment Time: " + appointmentTime);
    }
}

class EmergencyPatient extends Patient {

    EmergencyPatient(String id, String name, int age) {
        super(id, name, age);
    }

    @Override
    void displayPatientType() {
        System.out.println("Category: Emergency Patient");
    }

    @Override
    public void notifyPatient() {
        System.out.println("Emergency case notification sent.");
    }

    @Override
    public int calculatePriority() {
        return 1;
    }
}

public class HealthCentreAbstractionDemo {

    public static void main(String[] args) {

        Patient p1 = new WalkInPatient(
            "P101", "Arun", 35);

        Patient p2 = new AppointmentPatient(
            "P102", "Priya", 65, "10:30 AM");

        Patient p3 = new EmergencyPatient(
            "P103", "Kumar", 45);

        Patient[] patients = {p1, p2, p3};

        for (Patient p : patients) {

            System.out.println("\n----------------");

            p.displayDetails();
            p.displayPatientType();
            p.notifyPatient();

            // Default interface methods
            p.displayNotificationStatus();
            p.displayQueueStatus();

            int priority = p.calculatePriority();

            System.out.println("Priority: " + priority);

            // Static interface method
            System.out.println(
                "Valid Priority: " +
                QueueEligible.isValidPriority(priority)
            );
        }
    }
}
