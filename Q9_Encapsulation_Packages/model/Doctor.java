
package model;

public class Doctor {

    private String doctorId;
    private String name;
    private String specialization;
    private double consultationFee;

    public Doctor(String doctorId, String name,
                  String specialization, double consultationFee) {
        setDoctorId(doctorId);
        setName(name);
        setSpecialization(specialization);
        setConsultationFee(consultationFee);
    }

    public String getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(String doctorId) {
        if (doctorId == null || doctorId.trim().isEmpty()) {
            throw new IllegalArgumentException("Doctor ID cannot be blank.");
        }
        this.doctorId = doctorId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Doctor name cannot be blank.");
        }
        this.name = name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        if (specialization == null || specialization.trim().isEmpty()) {
            throw new IllegalArgumentException("Specialization cannot be blank.");
        }
        this.specialization = specialization;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(double consultationFee) {
        if (!Double.isFinite(consultationFee) || consultationFee < 0) {
            throw new IllegalArgumentException("Consultation fee must be a valid non-negative amount.");
        }
        this.consultationFee = consultationFee;
    }

    public void displayDetails() {
        System.out.println("Doctor ID: " + doctorId);
        System.out.println("Name: " + name);
        System.out.println("Specialization: " + specialization);
        System.out.println("Consultation Fee: " + consultationFee);
    }
}
