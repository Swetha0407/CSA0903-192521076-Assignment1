
import java.time.LocalDate;
import java.time.LocalTime;

public class Appointment {

    private final String appointmentId;
    private final Patient patient;
    private final Doctor doctor;
    private final LocalDate date;
    private final LocalTime time;
    private final AppointmentType appointmentType;

    public Appointment(String appointmentId, Patient patient, Doctor doctor,
                       LocalDate date, LocalTime time,
                       AppointmentType appointmentType) {

        if (appointmentId == null || appointmentId.trim().isEmpty()) {
            throw new IllegalArgumentException("Appointment ID cannot be blank.");
        }

        if (patient == null || doctor == null) {
            throw new IllegalArgumentException("Patient and doctor are required.");
        }

        if (date == null || time == null) {
            throw new IllegalArgumentException("Appointment date and time are required.");
        }

        if (appointmentType == null) {
            throw new IllegalArgumentException("Appointment type is required.");
        }

        this.appointmentId = appointmentId;
        this.patient = patient;
        this.doctor = doctor;
        this.date = date;
        this.time = time;
        this.appointmentType = appointmentType;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getTime() {
        return time;
    }

    public AppointmentType getAppointmentType() {
        return appointmentType;
    }

    public void displayAppointment() {
        System.out.println("Appointment ID: " + appointmentId);
        System.out.println("Patient: " + patient.getName());
        System.out.println("Doctor: " + doctor.getName());
        System.out.println("Date: " + date);
        System.out.println("Time: " + time);
        System.out.println("Appointment Type: " + appointmentType);
    }
}
