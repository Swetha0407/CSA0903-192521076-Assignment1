
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class HealthCentre {

    private final List<Patient> patients;
    private final List<Appointment> appointments;
    private final PriorityQueue<Patient> patientQueue;

    public HealthCentre() {

        patients = new ArrayList<>();
        appointments = new ArrayList<>();

        patientQueue = new PriorityQueue<>(
            Comparator.comparingInt(Patient::getPriority)
                      .thenComparingInt(Patient::getTokenNumber)
        );
    }

    // Register a new patient
    public void registerPatient(Patient patient) {

        if (patient == null) {
            System.out.println("Registration failed: Patient cannot be null.");
            return;
        }

        for (Patient existing : patients) {
            if (existing.getPatientId().equalsIgnoreCase(patient.getPatientId())) {
                System.out.println("Registration failed: Duplicate patient ID.");
                return;
            }
        }

        patients.add(patient);
        System.out.println("Patient registered successfully: " + patient.getName());
    }

    // Book an appointment
    public void bookAppointment(Appointment appointment) {

        if (appointment == null) {
            System.out.println("Booking failed: Appointment cannot be null.");
            return;
        }

        for (Appointment existing : appointments) {

            boolean sameDoctor = existing.getDoctor().getDoctorId()
                    .equalsIgnoreCase(appointment.getDoctor().getDoctorId());

            boolean samePatient = existing.getPatient().getPatientId()
                    .equalsIgnoreCase(appointment.getPatient().getPatientId());

            boolean sameSlot = existing.getDate().equals(appointment.getDate())
                    && existing.getTime().equals(appointment.getTime());

            if (sameDoctor && sameSlot) {
                System.out.println("Booking rejected: Doctor already has an appointment at this time.");
                return;
            }

            if (samePatient && sameSlot) {
                System.out.println("Booking rejected: Patient already has an appointment at this time.");
                return;
            }
        }

        appointments.add(appointment);
        System.out.println("Appointment booked successfully: "
                + appointment.getAppointmentId());
    }

    // Add patient to priority queue
    public void addToQueue(Patient patient) {

        if (patient == null) {
            System.out.println("Queue operation failed: Patient cannot be null.");
            return;
        }

        if (!patients.contains(patient)) {
            System.out.println("Queue operation failed: Patient is not registered.");
            return;
        }

        if (patientQueue.contains(patient)) {
            System.out.println("Patient is already in the queue.");
            return;
        }

        patientQueue.offer(patient);
        System.out.println("Patient added to queue: " + patient.getName());
    }

    // Serve the next patient
    public Patient serveNextPatient() {

        Patient patient = patientQueue.poll();

        if (patient == null) {
            System.out.println("Queue is empty. No patients waiting.");
            return null;
        }

        System.out.println("Now serving: " + patient.getName()
                + " | Token: " + patient.getTokenNumber());

        return patient;
    }

    // Display queue in service order
    public void displayQueue() {

        if (patientQueue.isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }

        PriorityQueue<Patient> temporaryQueue =
                new PriorityQueue<>(patientQueue);

        System.out.println("\n--- Patient Queue ---");

        while (!temporaryQueue.isEmpty()) {
            Patient patient = temporaryQueue.poll();

            System.out.println("Token: " + patient.getTokenNumber()
                    + " | Name: " + patient.getName()
                    + " | Category: " + patient.getCategory()
                    + " | Priority: " + patient.getPriority());
        }
    }

    // Generate bill for an appointment
    public Bill generateBill(Appointment appointment) {

        if (appointment == null || !appointments.contains(appointment)) {
            System.out.println("Bill generation failed: Invalid appointment.");
            return null;
        }

        Bill bill = new Bill(appointment);
        bill.displayBill();

        return bill;
    }

    public int getPatientCount() {
        return patients.size();
    }

    public int getAppointmentCount() {
        return appointments.size();
    }
}
