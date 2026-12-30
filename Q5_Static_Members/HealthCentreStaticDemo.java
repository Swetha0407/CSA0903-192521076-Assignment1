
class Patient {
    String patientId;
    String name;
    int tokenNumber;

    // Static members shared by all Patient objects
    static int registeredPatientCount = 0;
    static int nextTokenNumber = 100;

    // Constructor
    Patient(String patientId, String name) {
        this.patientId = patientId;
        this.name = name;

        this.tokenNumber = generateToken();
        registeredPatientCount++;
    }

    // Static method to generate unique tokens
    static int generateToken() {
        return nextTokenNumber++;
    }

    // Static method to display registered patient count
    static void displayPatientCount() {
        System.out.println(
            "Total Registered Patients: " + registeredPatientCount
        );
    }

    void displayPatientDetails() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + name);
        System.out.println("Token Number: " + tokenNumber);
    }
}

public class HealthCentreStaticDemo {
    public static void main(String[] args) {

        // Creating patient objects
        Patient p1 = new Patient("P101", "Arun");
        Patient p2 = new Patient("P102", "Priya");
        Patient p3 = new Patient("P103", "Kumar");

        System.out.println("PATIENT DETAILS");
        System.out.println("----------------");

        p1.displayPatientDetails();
        System.out.println();

        p2.displayPatientDetails();
        System.out.println();

        p3.displayPatientDetails();
        System.out.println();

        // Accessing static method using class name
        Patient.displayPatientCount();

        System.out.println(
            "Next Available Token: " + Patient.nextTokenNumber
        );

        // Demonstrating object reference
        Patient p4 = new Patient("P104", "Divya");

        p4 = null;

        System.out.println(
            "\nP4 reference is now null."
        );

        System.out.println(
            "P4 object is eligible for garbage collection."
        );

        Patient.displayPatientCount();
    }
}
