
package application;

import java.time.LocalDate;
import java.time.LocalTime;

import model.Patient;
import model.Doctor;
import model.Appointment;
import service.AppointmentService;

public class HealthCentreApp {

    public static void main(String[] args) {

        AppointmentService service = new AppointmentService();

        Patient patient1 = new Patient("P101", "Arun", 25);
        Patient patient2 = new Patient("P102", "Priya", 30);

        Doctor doctor1 = new Doctor(
            "D101", "Dr. Kumar", "Cardiology", 500
        );

        Doctor doctor2 = new Doctor(
            "D102", "Dr. Meena", "Dermatology", 400
        );

        LocalDate date = LocalDate.of(2027, 1, 5);
        LocalTime time = LocalTime.of(10, 30);

        System.out.println("COMMUNITY HEALTH-CENTRE APPOINTMENT SYSTEM");
        System.out.println("------------------------------------------");

        // Test 1: Valid appointment
        Appointment appointment1 = new Appointment(
            "A101", patient1, doctor1, date, time
        );

        service.bookAppointment(appointment1);

        // Test 2: Another valid appointment
        Appointment appointment2 = new Appointment(
            "A102", patient2, doctor2, date, time
        );

        service.bookAppointment(appointment2);

        // Test 3: Doctor conflict
        try {
            Appointment appointment3 = new Appointment(
                "A103", patient2, doctor1, date, time
            );
            service.bookAppointment(appointment3);
        } catch (IllegalArgumentException e) {
            System.out.println("Booking rejected: " + e.getMessage());
        }

        // Test 4: Patient conflict
        try {
            Appointment appointment4 = new Appointment(
                "A104", patient1, doctor2, date, time
            );
            service.bookAppointment(appointment4);
        } catch (IllegalArgumentException e) {
            System.out.println("Booking rejected: " + e.getMessage());
        }

        // Test 5: Invalid patient age
        try {
            Patient invalidPatient = new Patient(
                "P103", "Ravi", -5
            );
        } catch (IllegalArgumentException e) {
            System.out.println("Patient rejected: " + e.getMessage());
        }

        // Test 6: Blank patient ID
        try {
            Patient invalidPatient = new Patient(
                " ", "Kiran", 22
            );
        } catch (IllegalArgumentException e) {
            System.out.println("Patient rejected: " + e.getMessage());
        }

        // Test 7: Negative consultation fee
        try {
            Doctor invalidDoctor = new Doctor(
                "D103", "Dr. Raj", "General Medicine", -200
            );
        } catch (IllegalArgumentException e) {
            System.out.println("Doctor rejected: " + e.getMessage());
        }

        // Display final appointment records
        service.displayAllAppointments();

        System.out.println(
            "\nTotal successful appointments: "
            + service.getAppointmentCount()
        );
    }
}
