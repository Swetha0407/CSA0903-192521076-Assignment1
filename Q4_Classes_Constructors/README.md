# Q4 – Design Classes, Objects and Constructors

## 1. Introduction

Object-oriented programming allows the health-centre system to represent real-world entities using classes and objects.

The four main classes designed for this system are Patient, Doctor, Appointment and Bill. Each class contains appropriate attributes, methods and constructors to manage its respective responsibilities.

## 2. Class Definitions

### A. Patient Class

**Purpose:** Stores patient information and manages patient details.

**Attributes:**
- patientId – Unique identification of the patient.
- name – Patient's name.
- age – Patient's age.
- phoneNumber – Contact number.

**Methods:**
- getPatientDetails() – Displays patient information.
- updatePhoneNumber() – Updates the contact number.

**Constructors:**
- Constructor accepting patient ID and name.
- Overloaded constructor accepting patient ID, name and age.

### B. Doctor Class

**Purpose:** Maintains doctor information and consultation details.

**Attributes:**
- doctorId – Unique doctor identification.
- name – Doctor's name.
- specialization – Medical specialisation.
- consultationFee – Consultation charges.

**Methods:**
- displayDoctorDetails() – Displays doctor information.
- updateConsultationFee() – Updates consultation charges.

**Constructor:** Parameterised constructor to initialise doctor details.

### C. Appointment Class

**Purpose:** Represents an appointment between a patient and a doctor.

**Attributes:**
- appointmentId – Unique appointment identification.
- patient – Reference to a Patient object.
- doctor – Reference to a Doctor object.
- appointmentDate – Scheduled date.
- appointmentTime – Scheduled time.

**Methods:**
- displayAppointment() – Displays appointment details.
- cancelAppointment() – Cancels the appointment.

**Constructor:** Parameterised constructor accepting patient, doctor, date and time.

### D. Bill Class

**Purpose:** Calculates and maintains the consultation bill.

**Attributes:**
- billId – Unique bill identification.
- appointment – Reference to an Appointment object.
- discount – Applicable discount.
- totalAmount – Final payable amount.

**Methods:**
- calculateBill() – Calculates the final bill.
- displayBill() – Displays billing information.

**Constructor:** Parameterised constructor accepting appointment details and discount.

## 3. Object Relationships

1. A Patient can have multiple appointments over time.
2. A Doctor can attend multiple appointments.
3. Each Appointment connects one Patient with one Doctor.
4. Each Bill is associated with an Appointment.

The Appointment class maintains references to Patient and Doctor objects instead of duplicating their information.

The Bill class maintains a reference to the Appointment object, allowing it to access the associated consultation details.

## 4. Constructor Overloading

Constructor overloading means defining multiple constructors in the same class with different parameter lists.

In the Patient class, two constructors are provided:

- One accepts patient ID and name.
- Another accepts patient ID, name and age.

This allows objects to be created with different levels of initial information.

## 5. Use of this and super

### this Keyword

The `this` keyword refers to the current object. It distinguishes instance variables from constructor parameters having the same name.

It is also used to call another constructor in the same class using `this()`.

### super Keyword

The `super` keyword refers to the immediate parent class.

A common parent class named BaseRecord is introduced to store a reusable record ID.

The Appointment and Bill classes extend BaseRecord and invoke its constructor using `super(id)`.

This demonstrates constructor chaining and reuse of parent-class members.

## 6. Object Creation

The following objects are created in the main method:

- `p1` – Object of Patient class.
- `d1` – Object of Doctor class.
- `a1` – Object of Appointment class.
- `b1` – Object of Bill class.

The Appointment object contains references to the Patient and Doctor objects. The Bill object contains a reference to the Appointment object.

This demonstrates how objects interact with each other in the application.

## 7. Prevention of Invalid Object States

Constructors contain validation conditions to prevent invalid objects from being created.

The following checks are implemented:

1. Patient ID and name cannot be empty.
2. Patient age must be between 0 and 120.
3. Doctor ID, name and specialisation cannot be empty.
4. Consultation fee cannot be negative.
5. Appointment must have valid patient, doctor, date and time references.
6. Bill must have a valid appointment and a discount between 0 and 100 percent.

If invalid values are provided, the constructor throws an `IllegalArgumentException`.

This ensures that essential information is validated during object creation.

## 8. Execution

The Java implementation is stored in `HealthCentreDemo.java`.

**Compilation:**

`javac HealthCentreDemo.java`

**Execution:**

`java HealthCentreDemo`

### Expected Output

```text
Patient: Arun
Patient ID: P101
Age: 65

Doctor: Dr. Priya
Specialization: Cardiology
Fee: 500.00

Appointment ID: A101
Patient: Arun
Doctor: Dr. Priya
Date: 2026-12-25
Time: 10:30

Bill ID: B101
Consultation Fee: 500.00
Discount: 10.00%
Total Amount: 450.00
```

## 9. Conclusion

The class design provides a structured representation of the health-centre system using object-oriented programming principles. Constructor overloading provides flexibility in object creation, while `this` and `super` help initialise and reuse object information. Object relationships reduce data duplication, and validation prevents invalid object states. This design makes the system more organised, reusable and maintainable.