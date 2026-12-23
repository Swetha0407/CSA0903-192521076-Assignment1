# Q1 – Analyse the Problem and Identify Objects

## 1. Problem Understanding

The Community Health-Centre Appointment and Queue Management System is designed to manage patient registration, doctor schedules, appointment allocation, token generation, waiting queues and bill generation.

The system supports both walk-in patients and patients with prior appointments. It also provides priority handling for senior citizens and emergency cases. The application follows an object-oriented approach by dividing the system into multiple classes, each responsible for a specific operation.

## 2. Inputs and Outputs

**Inputs:**
- Patient details such as patient ID, name, age and contact number.
- Patient category (Walk-in, Appointment or Emergency).
- Doctor details, specialisation and consultation fee.
- Appointment date and time.
- Payment details and payment status.
- Emergency status and priority information.

**Outputs:**
- Patient registration confirmation.
- Unique token number for each patient.
- Available appointment slots and booking confirmation.
- Priority-based waiting queue.
- Consultation bill and payment status.
- Daily summary containing patient and appointment details.

## 3. Identification of Candidate Classes

| Class | Attributes | Responsibilities / Methods |
|---|---|---|
| Patient | patientId, name, age, phoneNumber, category | registerPatient(), updateDetails() |
| Doctor | doctorId, name, specialization, consultationFee, schedule | checkAvailability(), updateSchedule() |
| Appointment | appointmentId, patient, doctor, dateTime, status | bookAppointment(), cancelAppointment() |
| Token | tokenNumber, issueTime, priority | generateToken(), displayToken() |
| Bill | billId, consultationFee, discount, totalAmount, paymentStatus | calculateBill(), processPayment() |
| QueueManager | waitingQueue, currentToken | addPatient(), getNextPatient() |
| HealthCentre | patientList, doctorList, appointmentList | registerPatient(), generateDailySummary() |

## 4. Justification for Each Class

1. **Patient:** Maintains individual patient information and supports patient registration and updating personal details.

2. **Doctor:** Stores doctor information, specialisation, consultation charges and availability. It helps manage doctor schedules.

3. **Appointment:** Represents the relationship between a patient and a doctor for a particular date and time. It handles appointment booking and cancellation.

4. **Token:** Generates and maintains unique token numbers and stores the priority assigned to patients.

5. **Bill:** Handles consultation charges, applicable discounts, final bill calculation and payment status.

6. **QueueManager:** Maintains the waiting queue and selects the next patient based on emergency and senior-citizen priority rules.

7. **HealthCentre:** Acts as the main coordinating class that manages patient records, doctors, appointments and daily operations.

## 5. Business Rules and Assumptions

The following rules are considered while designing the system:

1. **Token Uniqueness:** Every patient receives a unique token number for the particular working day. Token numbering can restart on the next working day, but previously issued tokens must not be duplicated within the same day.

2. **Appointment Conflicts:** A doctor cannot have two appointments scheduled for the same time slot. A patient cannot book multiple appointments for the same time.

3. **Emergency Handling:** Emergency patients receive the highest priority, followed by senior citizens and then regular patients. Patients within the same priority category are served in token order.

4. **Appointment Availability:** Patients can book appointments only during the doctor's available working hours and in unoccupied time slots.

5. **Billing:** The consultation fee depends on the selected doctor. Applicable discounts or subsidies are deducted before calculating the final amount.

6. **Patient Validation:** Patient IDs must be unique, age must be within a valid range, and mandatory details such as name and contact information cannot be blank.

## 6. Distinction Between Entities, Attributes and Operations

- **Entities:** Patient, Doctor, Appointment, Token and Bill represent real-world objects or concepts in the system.
- **Attributes:** These describe the properties of entities. For example, patientId, name and age are attributes of the Patient class.
- **Operations:** These represent the actions performed by the entities. For example, registerPatient(), bookAppointment() and calculateBill() are operations.

An entity represents what the system manages, attributes describe its data, and operations define its behaviour.

## 7. Conclusion

The proposed object-oriented design divides the health-centre application into independent classes with clearly defined responsibilities. Each class manages a specific part of the system, improving modularity, maintainability and code reusability. This design also makes it easier to introduce new patient categories, appointment types and billing policies without affecting the entire application.