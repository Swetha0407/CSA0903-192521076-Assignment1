# Q3 – Develop the Decision and Iteration Logic

## 1. Introduction

The Community Health-Centre Appointment and Queue Management System requires decision-making and iteration to allocate appointment slots and manage patients waiting for consultation.

Two important operations are considered:

1. Allocating the next available appointment slot.
2. Selecting the next patient from the waiting queue based on priority.

The algorithms use conditional statements and loops to ensure that appointments are allocated correctly and patients are attended in the appropriate order.

---

## 2. Algorithm A – Allocating the Next Available Appointment Slot

### Objective

To identify and allocate the next available appointment slot for a patient based on the selected doctor's schedule.

### Pseudocode

```text
ALGORITHM AllocateAppointmentSlot

INPUT: DoctorID, RequestedDate, PatientID
OUTPUT: Appointment confirmation or unavailability message

BEGIN

    IF PatientID is empty OR DoctorID is empty THEN
        DISPLAY "Invalid patient or doctor details"
        RETURN
    END IF

    IF RequestedDate is earlier than CurrentDate THEN
        DISPLAY "Invalid appointment date"
        RETURN
    END IF

    SET SlotFound = FALSE

    FOR EACH Slot in DoctorSchedule[DoctorID] DO

        IF Slot is outside DoctorWorkingHours THEN
            CONTINUE
        END IF

        IF Slot is already booked THEN
            CONTINUE
        END IF

        IF Patient already has an appointment at Slot THEN
            CONTINUE
        END IF

        BOOK Slot for PatientID
        SET SlotFound = TRUE

        DISPLAY "Appointment successfully allocated"
        DISPLAY Slot

        BREAK

    END FOR

    IF SlotFound = FALSE THEN
        DISPLAY "No available appointment slot"
    END IF

END
```

### Explanation

- The algorithm first validates the patient ID, doctor ID and requested date.
- It checks each slot in the selected doctor's schedule.
- `CONTINUE` skips slots that are outside working hours, already booked or conflicting with the patient's existing appointment.
- When an available slot is found, it is allocated to the patient.
- `BREAK` terminates the loop after successfully allocating the first available slot.
- If no suitable slot is found, the system displays an unavailability message.

---

## 3. Algorithm B – Selecting the Next Patient from the Waiting Queue

### Objective

To select the next patient for consultation based on priority.

### Priority Rules

The following priority order is maintained:

| Patient Category | Priority |
|---|---|
| Emergency Patient | 1 – Highest |
| Senior Citizen | 2 |
| Regular Patient | 3 – Lowest |

If two patients belong to the same priority category, the patient with the earlier token number is selected first.

### Pseudocode

```text
ALGORITHM SelectNextPatient

INPUT: WaitingQueue
OUTPUT: Next patient for consultation

BEGIN

    IF WaitingQueue is EMPTY THEN
        DISPLAY "No patients waiting"
        RETURN
    END IF

    SET SelectedPatient = NULL

    FOR EACH Patient in WaitingQueue DO

        IF Patient is not eligible for consultation THEN
            CONTINUE
        END IF

        IF SelectedPatient = NULL THEN
            SET SelectedPatient = Patient
            CONTINUE
        END IF

        IF Patient.Priority < SelectedPatient.Priority THEN
            SET SelectedPatient = Patient

        ELSE IF Patient.Priority = SelectedPatient.Priority THEN

            IF Patient.TokenNumber < SelectedPatient.TokenNumber THEN
                SET SelectedPatient = Patient
            END IF

        END IF

    END FOR

    IF SelectedPatient = NULL THEN
        DISPLAY "No eligible patient available"
        RETURN
    END IF

    REMOVE SelectedPatient from WaitingQueue

    DISPLAY "Next patient selected"
    DISPLAY SelectedPatient.PatientID
    DISPLAY SelectedPatient.TokenNumber

END
```

### Explanation

- The algorithm first checks whether the waiting queue is empty.
- It examines each patient in the queue.
- Ineligible patients are skipped using `CONTINUE`.
- The patient with the highest priority is selected.
- If two patients have the same priority, the lower token number is given preference.
- The selected patient is removed from the waiting queue to prevent duplicate selection.
- If no eligible patient exists, the system displays an appropriate message.

---

## 4. Decision and Iteration Statements

The following Java control statements are useful in implementing the algorithms.

### A. if–else

Used to make decisions based on conditions.

Example:

```java
if (patientAge >= 60) {
    System.out.println("Senior Citizen");
} else {
    System.out.println("Regular Patient");
}
```

It helps identify patient categories and determine priority.

### B. switch

Used when one variable can have multiple predefined values.

Example:

```java
switch (patientCategory) {
    case "EMERGENCY":
        priority = 1;
        break;

    case "SENIOR":
        priority = 2;
        break;

    case "REGULAR":
        priority = 3;
        break;

    default:
        System.out.println("Invalid category");
}
```

It makes category-based priority assignment easier to understand.

### C. break

Terminates a loop or exits a switch case.

In appointment allocation, `break` is used after finding the first available slot so that unnecessary searching is avoided.

### D. continue

Skips the current iteration and proceeds to the next iteration.

In the appointment algorithm, it skips unavailable slots. In queue management, it skips patients who are not eligible for consultation.

### E. return

Terminates the execution of a method or algorithm and returns control to the calling method.

It is used when invalid details are entered, when the waiting queue is empty or when further processing is unnecessary.

---

## 5. Boundary Conditions and Loop Termination

The following conditions are considered to ensure that the algorithms work correctly.

| Condition | Expected Behaviour |
|---|---|
| Invalid patient or doctor ID | Reject appointment allocation |
| Appointment date in the past | Reject the request |
| No available appointment slots | Display an unavailability message |
| All slots already booked | Terminate the loop without booking |
| Empty waiting queue | Display that no patients are waiting |
| Only one patient in queue | Select that patient if eligible |
| Multiple emergency patients | Select the one with the lowest token number |
| Same priority for multiple patients | Follow token-number order |
| No eligible patients | Display an appropriate message |

**Loop termination:**

- The appointment allocation loop terminates when an available slot is found using `BREAK` or when all slots have been checked.
- The patient selection loop examines all waiting patients to identify the highest-priority eligible patient.
- Both algorithms have finite loops, ensuring that execution does not continue indefinitely.
- `RETURN` terminates processing when an early validation or empty-queue condition is encountered.

---

## 6. Conclusion

The decision and iteration logic ensures that appointment slots are allocated without scheduling conflicts and that patients are selected according to their priority. Conditional statements handle different situations, while loops systematically examine available slots and waiting patients. Boundary conditions and proper loop termination prevent invalid operations and ensure reliable queue management.