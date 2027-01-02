
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public class HealthCentreSystem {

    public static void main(String[] args) {

        HealthCentre centre = new HealthCentre();

        System.out.println("==========================================");
        System.out.println(" COMMUNITY HEALTH-CENTRE MANAGEMENT SYSTEM");
        System.out.println("==========================================");

        // 1. Create doctors
        Doctor doctor1 = new Doctor(
                "D101", "Dr. Kumar", new BigDecimal("500"));

        Doctor doctor2 = new Doctor(
                "D102", "Dr. Meena", new BigDecimal("600"));

        System.out.println("\n--- DOCTOR DETAILS ---");
        doctor1.displayDoctor();
        doctor2.displayDoctor();

        // 2. Register patients
        System.out.println("\n--- PATIENT REGISTRATION ---");

        Patient p1 = new Patient(
                "P101", "Arun", 25, Patient.Category.REGULAR);

        Patient p2 = new Patient(
                "P102", "Priya", 65, Patient.Category.SENIOR);

        Patient p3 = new Patient(
                "P103", "Rahul", 40, Patient.Category.EMERGENCY);

        Patient p4 = new Patient(
                "P104", "Divya", 30, Patient.Category.REGULAR);

        centre.registerPatient(p1);
        centre.registerPatient(p2);
        centre.registerPatient(p3);
        centre.registerPatient(p4);

        // Boundary test: age 0
        try {
            Patient child = new Patient(
                    "P105", "Baby", 0, Patient.Category.REGULAR);
            centre.registerPatient(child);
        } catch (IllegalArgumentException e) {
            System.out.println("Boundary test passed: " + e.getMessage());
        }

        // Invalid test: age above 120
        try {
            new Patient("P106", "Invalid", 125, Patient.Category.REGULAR);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid input rejected: " + e.getMessage());
        }

        // Duplicate patient ID test
        centre.registerPatient(
                new Patient("P101", "Duplicate", 30, Patient.Category.REGULAR));

        // 3. Book appointments
        System.out.println("\n--- APPOINTMENT BOOKING ---");

        LocalDate date = LocalDate.of(2027, 1, 10);

        Appointment a1 = new Appointment(
                "A101", p1, doctor1, date,
                LocalTime.of(9, 30), AppointmentType.IN_PERSON);

        Appointment a2 = new Appointment(
                "A102", p2, doctor1, date,
                LocalTime.of(10, 30), AppointmentType.TELECONSULTATION);

        Appointment a3 = new Appointment(
                "A103", p3, doctor2, date,
                LocalTime.of(9, 30), AppointmentType.IN_PERSON);

        Appointment a4 = new Appointment(
                "A104", p4, doctor2, date,
                LocalTime.of(11, 30), AppointmentType.TELECONSULTATION);

        centre.bookAppointment(a1);
        centre.bookAppointment(a2);
        centre.bookAppointment(a3);
        centre.bookAppointment(a4);

        // Appointment conflict test
        Appointment conflict = new Appointment(
                "A105", p4, doctor1, date,
                LocalTime.of(9, 30), AppointmentType.IN_PERSON);

        centre.bookAppointment(conflict);

        // 4. Queue management
        System.out.println("\n--- QUEUE MANAGEMENT ---");

        centre.addToQueue(p1);
        centre.addToQueue(p2);
        centre.addToQueue(p3);
        centre.addToQueue(p4);

        centre.displayQueue();

        System.out.println("\n--- SERVING PATIENTS ---");

        centre.serveNextPatient();
        centre.serveNextPatient();
        centre.serveNextPatient();
        centre.serveNextPatient();

        // Empty queue test
        centre.serveNextPatient();

        // 5. Bill generation
        System.out.println("\n--- BILL GENERATION ---");

        centre.generateBill(a1);
        centre.generateBill(a2);
        centre.generateBill(a3);
        centre.generateBill(a4);

        // 6. Negative consultation fee test
        System.out.println("\n--- INVALID DOCTOR DETAILS TEST ---");

        try {
            new Doctor("D103", "Dr. Invalid", new BigDecimal("-100"));
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid doctor rejected: " + e.getMessage());
        }

        // 7. System summary
        System.out.println("\n--- SYSTEM SUMMARY ---");
        System.out.println("Registered Patients: " + centre.getPatientCount());
        System.out.println("Successful Appointments: " + centre.getAppointmentCount());

        System.out.println("\n==========================================");
        System.out.println("       SYSTEM EXECUTION COMPLETED");
        System.out.println("==========================================");
    }
}
