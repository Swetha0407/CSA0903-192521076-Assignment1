
import java.math.BigDecimal;
import java.math.RoundingMode;

public class Bill {

    private final Appointment appointment;
    private final BigDecimal baseFee;
    private final BigDecimal teleConsultationDiscount;
    private final BigDecimal seniorSubsidy;
    private final BigDecimal finalAmount;

    public Bill(Appointment appointment) {

        if (appointment == null) {
            throw new IllegalArgumentException("Appointment cannot be null.");
        }

        this.appointment = appointment;
        this.baseFee = appointment.getDoctor().getConsultationFee();

        BigDecimal amount = baseFee;

        // Apply 20% tele-consultation discount
        if (appointment.getAppointmentType() == AppointmentType.TELECONSULTATION) {
            amount = amount.multiply(new BigDecimal("0.80"));
        }

        this.teleConsultationDiscount =
                baseFee.subtract(amount);

        // Apply 50% subsidy for senior patients
        Patient patient = appointment.getPatient();

        if (patient.getCategory() == Patient.Category.SENIOR
                || patient.getAge() >= 60) {
            amount = amount.multiply(new BigDecimal("0.50"));
        }

        this.seniorSubsidy =
                appointment.getAppointmentType() == AppointmentType.TELECONSULTATION
                || patient.getCategory() == Patient.Category.SENIOR
                || patient.getAge() >= 60
                ? baseFee.multiply(new BigDecimal("0.50"))
                    .subtract(amount.min(baseFee.multiply(new BigDecimal("0.50"))))
                : BigDecimal.ZERO;

        this.finalAmount = amount.setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal getFinalAmount() {
        return finalAmount;
    }

    public void displayBill() {

        System.out.println("\n========== HEALTH CENTRE BILL ==========");
        System.out.println("Appointment ID: " + appointment.getAppointmentId());
        System.out.println("Patient Name: " + appointment.getPatient().getName());
        System.out.println("Doctor Name: " + appointment.getDoctor().getName());
        System.out.println("Appointment Type: " + appointment.getAppointmentType());
        System.out.println("Base Consultation Fee: Rs. " + baseFee);
        System.out.println("Tele-consultation Discount: Rs. "
                + teleConsultationDiscount);
        System.out.println("Senior Subsidy: Rs. " + seniorSubsidy);
        System.out.println("----------------------------------------");
        System.out.println("Final Amount: Rs. " + finalAmount);
        System.out.println("========================================");
    }
}
