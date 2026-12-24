import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
class BaseRecord {
    protected String id;

    BaseRecord(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Invalid ID");
        }
        this.id = id;
    }
}
class Patient {
    String patientId;
    String name;
    int age;
    // Constructor overloading
    Patient(String patientId, String name) {
        this(patientId, name, 0);
    }
    Patient(String patientId, String name, int age) {
        if (patientId == null || patientId.isBlank()
                || name == null || name.isBlank()
                || age < 0 || age > 120) {
            throw new IllegalArgumentException(
                "Invalid patient details");
        }
        this.patientId = patientId;
        this.name = name;
        this.age = age;
    }
    void getPatientDetails() {
        System.out.println("Patient: " + name);
        System.out.println("Patient ID: " + patientId);
        System.out.println("Age: " + age);
    }
}
class Doctor {
    String doctorId;
    String name;
    String specialization;
    BigDecimal consultationFee;
    Doctor(String doctorId, String name,
           String specialization, BigDecimal fee) {

        if (doctorId == null || doctorId.isBlank()
                || name == null || name.isBlank()
                || specialization == null || specialization.isBlank()
                || fee == null || fee.signum() < 0) {
            throw new IllegalArgumentException(
                "Invalid doctor details");
        }

        this.doctorId = doctorId;
        this.name = name;
        this.specialization = specialization;
        this.consultationFee = fee;
    }

    void displayDoctorDetails() {
        System.out.println("Doctor: " + name);
        System.out.println("Specialization: " + specialization);
        System.out.println("Fee: " + consultationFee);
    }
}

class Appointment extends BaseRecord {
    Patient patient;
    Doctor doctor;
    LocalDate appointmentDate;
    LocalTime appointmentTime;

    Appointment(String id, Patient patient, Doctor doctor,
                LocalDate date, LocalTime time) {

        super(id);

        if (patient == null || doctor == null
                || date == null || time == null) {
            throw new IllegalArgumentException(
                "Invalid appointment");
        }

        this.patient = patient;
        this.doctor = doctor;
        this.appointmentDate = date;
        this.appointmentTime = time;
    }

    void displayAppointment() {
        System.out.println("Appointment ID: " + id);
        System.out.println("Patient: " + patient.name);
        System.out.println("Doctor: " + doctor.name);
        System.out.println("Date: " + appointmentDate);
        System.out.println("Time: " + appointmentTime);
    }
}

class Bill extends BaseRecord {
    Appointment appointment;
    BigDecimal discount;
    BigDecimal totalAmount;

    Bill(String id, Appointment appointment, BigDecimal discount) {
        super(id);

        if (appointment == null || discount == null
                || discount.signum() < 0
                || discount.compareTo(BigDecimal.ONE) > 0) {
            throw new IllegalArgumentException(
                "Invalid bill details");
        }

        this.appointment = appointment;
        this.discount = discount;
        this.totalAmount = calculateBill();
    }

    BigDecimal calculateBill() {
        return appointment.doctor.consultationFee
                .multiply(BigDecimal.ONE.subtract(discount));
    }

    void displayBill() {
        System.out.println("Bill ID: " + id);
        System.out.println("Consultation Fee: "
                + appointment.doctor.consultationFee);
        System.out.println("Discount: "
                + discount.multiply(new BigDecimal("100")) + "%");
        System.out.println("Total Amount: "
                + totalAmount.setScale(2,
                java.math.RoundingMode.HALF_UP));
    }
}

public class HealthCentreDemo {
    public static void main(String[] args) {

        Patient p1 = new Patient("P101", "Arun", 65);

        Doctor d1 = new Doctor(
            "D101", "Dr. Priya", "Cardiology",
            new BigDecimal("500.00"));

        Appointment a1 = new Appointment(
            "A101", p1, d1,
            LocalDate.of(2026, 12, 25),
            LocalTime.of(10, 30));

        Bill b1 = new Bill(
            "B101", a1, new BigDecimal("0.10"));

        p1.getPatientDetails();
        System.out.println();

        d1.displayDoctorDetails();
        System.out.println();

        a1.displayAppointment();
        System.out.println();

        b1.displayBill();
    }
}
