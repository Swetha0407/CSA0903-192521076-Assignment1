
import java.math.BigDecimal;

public class Doctor {

    private final String doctorId;
    private final String name;
    private final BigDecimal consultationFee;

    public Doctor(String doctorId, String name, BigDecimal consultationFee) {

        if (doctorId == null || doctorId.trim().isEmpty()) {
            throw new IllegalArgumentException("Doctor ID cannot be blank.");
        }

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Doctor name cannot be blank.");
        }

        if (consultationFee == null || consultationFee.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Consultation fee must be non-negative.");
        }

        this.doctorId = doctorId;
        this.name = name;
        this.consultationFee = consultationFee;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getConsultationFee() {
        return consultationFee;
    }

    public void displayDoctor() {
        System.out.println("Doctor ID: " + doctorId);
        System.out.println("Doctor Name: " + name);
        System.out.println("Consultation Fee: Rs. " + consultationFee);
    }
}
