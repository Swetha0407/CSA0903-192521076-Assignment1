# Q8 – Introduce Abstraction and Interfaces

## 1. Introduction

Abstraction is an object-oriented programming concept that hides implementation details and exposes only the necessary functionality.

In the Community Health-Centre Appointment and Queue Management System, abstraction is used to define common patient behaviour while allowing different patient categories to implement their own specific operations.

An abstract class named Patient and two interfaces named Notifiable and QueueEligible are introduced.

## 2. Abstract Class – Patient

The Patient class is declared as an abstract class because it represents a general patient and is not intended to be instantiated directly.

**Attributes:**
- patientId – Unique patient identification.
- name – Patient's name.
- age – Patient's age.

**Methods:**
- displayDetails() – Displays common patient information.
- displayPatientType() – Abstract method implemented by child classes.

The abstract method allows each patient category to provide its own implementation.

The concrete displayDetails() method is shared by all child classes.

## 3. Interface – Notifiable

The Notifiable interface defines the notification functionality required by patient categories.

**Method:**
- notifyPatient() – Sends a notification to the patient.

Each implementing class provides its own notification implementation depending on the patient category.

A default method named displayNotificationStatus() is also provided to display the notification service status.

## 4. Interface – QueueEligible

The QueueEligible interface defines the functionality required for waiting queue management.

**Method:**
- calculatePriority() – Determines the patient's queue priority.

**Default Method:**
- displayQueueStatus() – Displays the patient's queue registration status.

**Static Method:**
- isValidPriority() – Checks whether a priority value falls within the accepted range of 1 to 3.

These methods help maintain common queue-related functionality across different patient categories.

## 5. Implementation in Patient Categories

The three patient categories extend the abstract Patient class and implement the required interface methods.

| Class | Notification Behaviour | Priority |
|---|---|---|
| WalkInPatient | Walk-in notification | 2 for senior citizens, otherwise 3 |
| AppointmentPatient | Appointment reminder | 2 for senior citizens, otherwise 3 |
| EmergencyPatient | Emergency notification | 1 |

Each child class implements:
- displayPatientType()
- notifyPatient()
- calculatePriority()

The AppointmentPatient class also maintains its appointment time.

## 6. Implementation of Multiple Interfaces

Java allows a class to implement multiple interfaces.

In this implementation, the abstract Patient class declares that it implements both Notifiable and QueueEligible.

```java id="ccmafk"
abstract class Patient implements Notifiable, QueueEligible {
    // Common patient information and behaviour
}
```

The concrete child classes provide implementations for the interface methods inherited through Patient.

This allows the patient hierarchy to support both notification and queue management functionality.

## 7. Default and Static Interface Methods

### Default Method

A default method provides an implementation inside an interface.

Example:

`displayQueueStatus()`

It displays a common queue registration message without requiring every implementing class to rewrite the same method.

### Static Method

A static interface method belongs to the interface itself and is accessed using its interface name.

Example:

`QueueEligible.isValidPriority(priority)`

It validates whether a priority value is within the accepted range.

Static interface methods are not inherited as instance methods by implementing classes.

## 8. Execution

The Java implementation is stored in `HealthCentreAbstractionDemo.java`.

**Compilation:**

`javac HealthCentreAbstractionDemo.java`

**Execution:**

`java HealthCentreAbstractionDemo`

### Expected Output

```text id="v7x4nq"
----------------
Patient ID: P101
Name: Arun
Age: 35
Category: Walk-in Patient
Walk-in patient notified.
Notification service is active.
Patient is registered in the waiting queue.
Priority: 3
Valid Priority: true

----------------
Patient ID: P102
Name: Priya
Age: 65
Category: Appointment Patient
Appointment reminder sent to patient.
Notification service is active.
Patient is registered in the waiting queue.
Priority: 2
Valid Priority: true

----------------
Patient ID: P103
Name: Kumar
Age: 45
Category: Emergency Patient
Emergency case notification sent.
Notification service is active.
Patient is registered in the waiting queue.
Priority: 1
Valid Priority: true
```

## 9. Conclusion

Abstraction helps separate common patient functionality from category-specific behaviour. The abstract Patient class provides a common structure, while the Notifiable and QueueEligible interfaces define contracts for notification and queue management. Implementing multiple interfaces improves flexibility, and default and static interface methods provide reusable functionality without unnecessary code duplication.