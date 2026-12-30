
class Patient {
    protected String patientId;
    protected String name;
    protected int age;

    Patient(String patientId, String name, int age) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;

        System.out.println("Patient constructor called");
    }

    int calculatePriority() {
        if (age >= 60) {
            return 2;
        }
        return 3;
    }

    void displayDetails() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

// Child class for walk-in patients
class WalkInPatient extends Patient {

    WalkInPatient(String patientId, String name, int age) {
        super(patientId, name, age);
        System.out.println("WalkInPatient constructor called");
    }

    @Override
    int calculatePriority() {
        return super.calculatePriority();
    }

    void registerWalkIn() {
        System.out.println("Walk-in registration completed.");
    }
}

// Child class for appointment patients
class AppointmentPatient extends Patient {
    String appointmentTime;

    AppointmentPatient(String patientId, String name,
                       int age, String appointmentTime) {

        super(patientId, name, age);
        this.appointmentTime = appointmentTime;

        System.out.println("AppointmentPatient constructor called");
    }

    @Override
    int calculatePriority() {
        return super.calculatePriority();
    }

    void displayAppointmentTime() {
        System.out.println("Appointment Time: " + appointmentTime);
    }
}

// Child class for emergency patients
class EmergencyPatient extends Patient {

    EmergencyPatient(String patientId, String name, int age) {
        super(patientId, name, age);
        System.out.println("EmergencyPatient constructor called");
    }

    @Override
    int calculatePriority() {
        return 1;
    }

    void provideEmergencyCare() {
        System.out.println("Emergency care required immediately.");
    }
}

public class HealthCentreInheritanceDemo {
    public static void main(String[] args) {

        System.out.println("WALK-IN PATIENT");
        WalkInPatient p1 =
            new WalkInPatient("P101", "Arun", 35);

        p1.displayDetails();
        p1.registerWalkIn();
        System.out.println("Priority: " + p1.calculatePriority());

        System.out.println("\nAPPOINTMENT PATIENT");
        AppointmentPatient p2 =
            new AppointmentPatient("P102", "Priya", 65, "10:30 AM");

        p2.displayDetails();
        p2.displayAppointmentTime();
        System.out.println("Priority: " + p2.calculatePriority());

        System.out.println("\nEMERGENCY PATIENT");
        EmergencyPatient p3 =
            new EmergencyPatient("P103", "Kumar", 45);

        p3.displayDetails();
        p3.provideEmergencyCare();
        System.out.println("Priority: " + p3.calculatePriority());
    }
}
