# Q7 – Override Behaviour and Use Polymorphism

## 1. Introduction

Polymorphism is an important object-oriented programming concept that allows the same method or interface to exhibit different behaviours depending on the situation.

In the Community Health-Centre Appointment and Queue Management System, polymorphism is used to calculate patient priorities according to their categories.

Two types of polymorphism are demonstrated:

1. Compile-time polymorphism through method overloading.
2. Runtime polymorphism through method overriding.

## 2. Method Overriding

Method overriding occurs when a child class provides its own implementation of a method already defined in its parent class.

The `calculatePriority()` method is defined in the Patient class and overridden in the WalkInPatient, AppointmentPatient and EmergencyPatient classes.

The priority rules are:

| Patient Category | Priority |
|---|---|
| Emergency Patient | 1 – Highest |
| Senior Citizen | 2 |
| Regular Patient | 3 – Lowest |

The parent-class method checks the patient's age and assigns priority 2 to senior citizens and priority 3 to regular patients.

The EmergencyPatient class overrides the method to always return priority 1.

The WalkInPatient and AppointmentPatient classes override the method while reusing the parent implementation through `super.calculatePriority()`.

This ensures that emergency patients receive the highest priority, while senior citizens are prioritised over regular patients.

## 3. Compile-Time Polymorphism – Method Overloading

Method overloading means defining multiple methods with the same name but different parameter lists within a class.

In the Patient class, the following methods are overloaded:

- `displayDetails()`
- `displayDetails(boolean showId)`

The first method displays the patient's name, while the second method can additionally display the patient ID.

The compiler determines which method to execute based on the arguments provided during the method call.

Example:

```java
p1.displayDetails();
p1.displayDetails(true);
```

This demonstrates compile-time polymorphism.

## 4. Runtime Polymorphism – Method Overriding

Runtime polymorphism allows a parent-class reference to refer to child-class objects and execute their overridden methods.

The program creates a parent-type array:

```java
Patient[] patients = {
    new WalkInPatient("P102", "Priya", 65),
    new AppointmentPatient("P103", "Kumar", 45),
    new EmergencyPatient("P104", "Divya", 30)
};
```

Although the array type is Patient, it stores objects belonging to three different child classes.

When `calculatePriority()` is called, Java executes the method belonging to the actual object type.

This behaviour is known as dynamic method dispatch.

## 5. Dynamic Dispatch Trace

Consider the following statement:

```java
p.calculatePriority();
```

When the loop processes the EmergencyPatient object:

1. The reference variable `p` is declared using the Patient type.
2. The actual object is an instance of EmergencyPatient.
3. Java identifies the overridden `calculatePriority()` method in EmergencyPatient.
4. The child-class implementation executes.
5. The method returns priority value 1.

Therefore, even though the reference is of the parent type, the child-class method is executed at runtime.

## 6. Role of Important Java Keywords and Methods

### A. @Override

The `@Override` annotation indicates that a method is intended to override a method from its parent class.

It helps the compiler identify incorrect method signatures and improves code readability.

### B. final

The `final` keyword prevents further modification or overriding of a method.

In the program, `displayPatientCategory()` is declared as final. Child classes cannot override this method.

A final class cannot be inherited, and a final variable cannot be reassigned after initialisation.

### C. equals()

The `equals()` method compares two objects for logical equality.

By default, the Object class implementation compares object identity. In the Patient class, it is overridden to compare patient IDs.

Therefore, two Patient objects with the same patient ID are considered equal even if they are separate objects.

### D. hashCode()

The `hashCode()` method returns an integer hash value representing an object.

It is overridden using the patient ID so that objects considered equal through `equals()` produce the same hash code.

This is important when storing patient objects in collections such as HashSet and HashMap.

## 7. Execution

The Java implementation is stored in `HealthCentrePolymorphismDemo.java`.

**Compilation:**

`javac HealthCentrePolymorphismDemo.java`

**Execution:**

`java HealthCentrePolymorphismDemo`

### Expected Output

```text
METHOD OVERLOADING
Patient: Arun
Patient: Arun
Patient ID: P101

RUNTIME POLYMORPHISM
Priya - Priority: 2
Kumar - Priority: 3
Divya - Priority: 1

OBJECT METHOD DEMONSTRATION
p1 equals p2: true
Same hash code: true
Patient category information
```

## 8. Conclusion

Polymorphism makes the health-centre system flexible by allowing different patient categories to implement their own priority behaviour. Method overloading demonstrates compile-time polymorphism, while method overriding and parent-type references demonstrate runtime polymorphism. The use of `@Override`, `final`, `equals()` and `hashCode()` further improves correctness and object handling.