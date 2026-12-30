# Q6 – Build an Inheritance Hierarchy

## 1. Introduction

Inheritance is an important concept in object-oriented programming that allows one class to acquire the attributes and methods of another class.

In the Community Health-Centre Appointment and Queue Management System, different categories of patients share common information but also have certain specialised behaviours.

Therefore, a parent class named `Patient` is created, and three specialised child classes are derived from it:

- WalkInPatient
- AppointmentPatient
- EmergencyPatient

## 2. Inheritance Hierarchy

The Patient class acts as the parent class and contains common attributes and methods.

**Parent Class: Patient**

Attributes:
- patientId
- name
- age

Methods:
- displayDetails()
- calculatePriority()

**Child Classes:**

### A. WalkInPatient

Inherits the common patient information from Patient.

Specialised behaviour:
- registerWalkIn()

This class represents patients who visit the health centre without a prior appointment.

### B. AppointmentPatient

Inherits the common patient information from Patient.

Additional attribute:
- appointmentTime

Specialised behaviour:
- displayAppointmentTime()

This class represents patients who have already booked an appointment.

### C. EmergencyPatient

Inherits the common patient information from Patient.

Specialised behaviour:
- provideEmergencyCare()

This class represents patients who require immediate medical attention.

## 3. Inherited and Specialised Members

| Class | Inherited Members | Specialised Members |
|---|---|---|
| Patient | None | Common patient details and priority calculation |
| WalkInPatient | patientId, name, age, displayDetails() | registerWalkIn() |
| AppointmentPatient | patientId, name, age, displayDetails() | appointmentTime, displayAppointmentTime() |
| EmergencyPatient | patientId, name, age, displayDetails() | provideEmergencyCare() |

The child classes reuse common patient information instead of declaring the same attributes repeatedly.

## 4. Constructor Execution Order

When an object of a child class is created, the parent-class constructor executes before the child-class constructor.

The `super()` keyword is used to invoke the parent-class constructor.

For example:

```java
class WalkInPatient extends Patient {

    WalkInPatient(String id, String name, int age) {
        super(id, name, age);
        System.out.println("WalkInPatient constructor called");
    }
}
```

When a WalkInPatient object is created:

1. The WalkInPatient constructor is invoked.
2. The `super()` statement calls the Patient constructor.
3. The Patient constructor initialises the common attributes.
4. Control returns to the WalkInPatient constructor.
5. The child-class constructor completes execution.

**Constructor execution order:**

Patient → WalkInPatient

The same process applies to AppointmentPatient and EmergencyPatient.

## 5. Use of super Keyword

The `super` keyword is used in the child classes to access parent-class constructors and methods.

In this implementation:

- `super(patientId, name, age)` calls the parent constructor.
- `super.calculatePriority()` invokes the parent-class priority calculation.

This avoids unnecessary duplication and allows child classes to reuse existing functionality.

## 6. UML Class Diagram

The following diagram represents the inheritance relationship.

```text
                    +----------------------+
                    |       Patient        |
                    +----------------------+
                    | - patientId: String  |
                    | - name: String       |
                    | - age: int           |
                    +----------------------+
                    | + displayDetails()   |
                    | + calculatePriority()|
                    +----------------------+
                              ^
                 _____________|_____________
                |             |             |
                |             |             |
       +----------------+ +---------------------+ +-------------------+
       | WalkInPatient  | | AppointmentPatient  | | EmergencyPatient  |
       +----------------+ +---------------------+ +-------------------+
       |                | | - appointmentTime   | |                   |
       +----------------+ +---------------------+ +-------------------+
       | + registerWalkIn()| + displayAppointmentTime()| + provideEmergencyCare() |
       +----------------+ +---------------------+ +-------------------+
```

The hollow triangular inheritance arrows point towards the parent class, Patient.

## 7. Priority Handling

The system follows the following priority order:

| Patient Category | Priority |
|---|---|
| Emergency Patient | 1 – Highest |
| Senior Citizen | 2 |
| Regular Patient | 3 – Lowest |

The `calculatePriority()` method is defined in the parent class and overridden in the EmergencyPatient class.

Emergency patients always receive the highest priority, while the parent implementation considers whether a patient is a senior citizen.

The priority values can later be used by the QueueManager to select the next patient.

## 8. Inheritance vs Composition

**Inheritance** represents an IS-A relationship, whereas composition represents a HAS-A relationship.

In this system, inheritance is suitable for representing the three patient categories because WalkInPatient, AppointmentPatient and EmergencyPatient are all types of Patient.

However, priority handling can be better represented using composition.

For example, senior-citizen priority is not limited to one patient category. A senior citizen can also be a walk-in patient or an appointment patient.

Therefore:

- Inheritance is used to represent patient categories and their specialised behaviours.
- Composition can be used to associate a separate priority policy with a patient.

This combination avoids forcing every priority rule into the inheritance hierarchy.

## 9. Conclusion

The inheritance hierarchy reduces code duplication by placing common patient attributes and behaviours in a parent class. The specialised child classes extend the parent class to support walk-in, appointment and emergency patient requirements. Constructor chaining and the `super` keyword ensure proper initialisation of inherited members. The design also supports future extensions while keeping common functionality reusable.