# Q5 – Apply Static Members and Object Life Cycle

## 1. Introduction

In the Community Health-Centre Appointment and Queue Management System, certain information must be shared across all patient objects rather than maintained separately for each patient.

Java provides the `static` keyword to declare class-level variables and methods. These members belong to the class itself and are shared by all its objects.

## 2. Identification of Static Members

The following information is suitable for static members:

| Static Member | Purpose |
|---|---|
| registeredPatientCount | Maintains the total number of registered patients |
| nextTokenNumber | Maintains the next available token number |
| generateToken() | Generates sequential token numbers |
| displayPatientCount() | Displays the total registered patient count |

These members are shared by all objects of the Patient class.

### Instance Members

The following information belongs to individual patient objects:

- patientId
- name
- tokenNumber

Each patient has different values for these attributes, so they should remain instance variables rather than static variables.

## 3. Java Implementation

The program is implemented in `HealthCentreStaticDemo.java`.

It demonstrates:

1. Static variables shared across patient objects.
2. Sequential token generation using a static method.
3. Automatic increment of registered patient count.
4. Accessing static members using the class name.
5. Object references and garbage collection eligibility.

Three Patient objects are created initially. Each object receives a unique token number, while the registered patient count is maintained as a shared class variable.

A fourth patient object is created to demonstrate how an object becomes eligible for garbage collection when its reference is set to null.

## 4. Limitations When Multiple Branches Operate Simultaneously

Static variables belong to the class and are shared by all objects within the same Java application.

If two health-centre branches operate simultaneously, using the same static token counter can create problems.

For example:

- Branch A and Branch B may generate tokens from the same sequence.
- Patient counts from both branches may be combined instead of maintained separately.
- A token generated in one branch may not represent the correct local queue.
- Concurrent updates to shared static variables may cause race conditions.

### Suggested Improvement

Instead of maintaining one global static token counter, each health-centre branch should have its own token-generation mechanism.

For example:

- Branch A: A001, A002, A003.
- Branch B: B001, B002, B003.

A separate HealthCentre object can maintain its own token sequence and patient count.

For a multi-branch production application, branch-specific counters should be maintained in a database or another shared persistent storage system to ensure consistency across application instances.

## 5. Object References and Object Life Cycle

An object in Java is created in memory using the `new` keyword.

Its life cycle can be explained through the following stages:

### A. Object Creation

When a Patient object is created using `new`, memory is allocated for the object and its constructor is executed.

Example:

`Patient p1 = new Patient("P101", "Arun");`

### B. Object Reference

The variable `p1` stores a reference to the Patient object. It allows the program to access the object's attributes and methods.

Multiple references can point to the same object.

### C. Object Usage

The object remains accessible as long as it can be reached through a reference.

For example, the program can access the patient's name and token number using `p1`.

### D. Object Becoming Eligible for Garbage Collection

When an object is no longer reachable through any active reference, it becomes eligible for garbage collection.

Example:

`p1 = null;`

If no other reference points to that object, it becomes eligible for garbage collection.

### E. Garbage Collection

Java automatically manages memory using its Garbage Collector.

The garbage collector identifies objects that are no longer reachable and can reclaim their memory.

Calling `System.gc()` only requests garbage collection; it does not guarantee immediate execution.

## 6. Execution

**Compilation:**

`javac HealthCentreStaticDemo.java`

**Execution:**

`java HealthCentreStaticDemo`

### Expected Output

```text
PATIENT DETAILS
----------------
Patient ID: P101
Name: Arun
Token Number: 100

Patient ID: P102
Name: Priya
Token Number: 101

Patient ID: P103
Name: Kumar
Token Number: 102

Total Registered Patients: 3
Next Available Token: 103

P4 reference is now null.
P4 object is eligible for garbage collection.
Total Registered Patients: 4
```

Note: The patient count remains 4 because the static counter tracks the number of registrations, not the number of currently reachable objects. Setting a reference to null does not automatically decrement the counter.

## 7. Conclusion

Static members help maintain common information such as token sequences and registered-patient counts without duplicating data in every object. However, a single global static counter is not suitable for independent health-centre branches. Object references determine whether objects remain accessible, while Java's garbage collector automatically manages memory occupied by unreachable objects.