import java.time.LocalDate;
import java.time.LocalTime;
import java.math.BigDecimal;
class Patient {
    String patientId;
    int age;
    int tokenNumber;
    LocalDate appointmentDate;
    LocalTime appointmentTime;
    BigDecimal consultationFee;
    PaymentStatus paymentStatus;
}
enum PaymentStatus {
    PAID, PENDING, FAILED
}
public class HealthCentreData {
    public static void main(String[] args) {
        String patientId = "P101";
        int age = 25;
        int tokenNumber = 101;
        LocalDate date = LocalDate.of(2026, 12, 25);
        LocalTime time = LocalTime.of(10, 30);
        BigDecimal fee = new BigDecimal("500.00");
        PaymentStatus status = PaymentStatus.PENDING;
        String[][] appointmentSlots = {
            {"09:00", "10:00", "11:00"},
            {"10:00", "11:00"},
            {"09:00", "10:00", "12:00"}
        };
        System.out.println("Patient ID: " + patientId);
        System.out.println("Age: " + age);
        System.out.println("Token: " + tokenNumber);
        System.out.println("Appointment: " + date + " " + time);
        System.out.println("Fee: " + fee);
        System.out.println("Payment: " + status);
    }
}