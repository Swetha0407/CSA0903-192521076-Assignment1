
package service;

import java.util.ArrayList;
import java.util.List;

import model.Appointment;

public class AppointmentService {

    private final List<Appointment> appointments;

    public AppointmentService() {
        appointments = new ArrayList<>();
    }

    public void bookAppointment(Appointment newAppointment) {

        if (newAppointment == null) {
            throw new IllegalArgumentException("Appointment cannot be null.");
        }

        for (Appointment existing : appointments) {

            if (existing.getAppointmentId()
                    .equals(newAppointment.getAppointmentId())) {
                throw new IllegalArgumentException(
                    "Appointment ID already exists."
                );
            }

            boolean sameDate = existing.getAppointmentDate()
                    .equals(newAppointment.getAppointmentDate());

            boolean sameTime = existing.getAppointmentTime()
                    .equals(newAppointment.getAppointmentTime());

            if (sameDate && sameTime) {

                if (existing.getDoctor().getDoctorId()
                        .equals(newAppointment.getDoctor().getDoctorId())) {
                    throw new IllegalArgumentException(
                        "Doctor already has an appointment at this time."
                    );
                }

                if (existing.getPatient().getPatientId()
                        .equals(newAppointment.getPatient().getPatientId())) {
                    throw new IllegalArgumentException(
                        "Patient already has an appointment at this time."
                    );
                }
            }
        }

        appointments.add(newAppointment);
        System.out.println("Appointment booked successfully!");
    }

    public void displayAllAppointments() {

        if (appointments.isEmpty()) {
            System.out.println("No appointments available.");
            return;
        }

        System.out.println("\n--- Appointment Records ---");

        for (Appointment appointment : appointments) {
            appointment.displayDetails();
            System.out.println("----------------------------");
        }
    }

    public int getAppointmentCount() {
        return appointments.size();
    }
}
