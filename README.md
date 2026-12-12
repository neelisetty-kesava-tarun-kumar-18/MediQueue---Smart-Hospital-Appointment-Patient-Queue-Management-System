# MediQueue – Smart Hospital Appointment and Queue Management System

## 1. Project Overview

MediQueue is a Java-based console application developed to simplify hospital appointment booking and patient queue management.

In many hospitals, appointments and patient queues are managed manually using registers and paper slips. This can make it difficult for patients to know their appointment details and waiting position.

MediQueue provides a simple solution by allowing patients to register, book appointments, check in, receive tokens, and check their queue positions.

Doctors can call the next patient and complete consultations through the system.

## 2. Project Objectives

- Simplify patient registration.
- Generate unique Patient IDs.
- Book appointments with available doctors.
- Generate tokens during patient check-in.
- Manage patient waiting queues.
- Display queue positions.
- Help doctors manage patient consultations.

## 3. Technologies Used

| Technology | Purpose |
|---|---|
| Java | Application development |
| Core Java | Programming logic |
| OOP | Object-oriented design |
| ArrayList | Store patients and appointments |
| Queue | Manage patient waiting lists |
| LinkedList | Queue implementation |
| Scanner | Read user input |
| Eclipse IDE | Development environment |

## 4. Project Structure

```text
MediQueue
│
└── src
    │
    ├── model
    │   ├── Person.java
    │   ├── Patient.java
    │   ├── Doctor.java
    │   ├── Appointment.java
    │   └── Token.java
    │
    ├── service
    │   └── HospitalManager.java
    │
    └── main
        └── MediQueue.java
```

## 5. Main Features

### 1. Patient Registration
- Register new patients.
- Generate unique Patient IDs.
- Store patient details.

### 2. View Patients
- Display registered patient details.

### 3. View Doctors
- Display available doctors and their specializations.

### 4. Book Appointment
- Book appointments using Patient ID and Doctor ID.
- Select appointment date and time.
- Generate a unique Appointment ID.

### 5. Patient Check-In
- Verify Appointment ID.
- Change appointment status to ARRIVED.
- Generate a unique token.
- Add the patient to the doctor's waiting queue.

### 6. Check Queue Position
- Check the patient's waiting position.
- Display the number of patients ahead.

### 7. View Waiting List
- Display patients waiting for a particular doctor.

### 8. Doctor Calls Next Patient
- Retrieve the next patient from the waiting queue.
- Change appointment status to CONSULTING.

### 9. Complete Consultation
- Save consultation notes.
- Change appointment status to COMPLETED.

### 10. View Appointments
- Display appointment details and current statuses.

## 6. Appointment Status Flow

```text
BOOKED
   |
   v
ARRIVED
   |
   v
CONSULTING
   |
   v
COMPLETED
```

## 7. OOP Concepts Implemented

| OOP Concept | Implementation |
|---|---|
| Encapsulation | Private variables with getters and setters |
| Inheritance | Patient and Doctor extend Person |
| Abstraction | Person is an abstract class |
| Polymorphism | Overriding displayDetails() |
| Association | Appointment connects Patient and Doctor |
| Constructors | Initialize objects |
| Method Overriding | Patient and Doctor provide their own displayDetails() |

## 8. Collections Used

### ArrayList
Used to maintain patient and appointment records.

### Queue
Used to manage patients waiting for consultation.

### LinkedList
Used as the underlying implementation of the Queue.

**Queue follows FIFO (First In, First Out).** The patient who joins the queue first is normally called first.

## 9. How to Run the Project

1. Install Java JDK.
2. Open Eclipse IDE.
3. Create a Java project named `MediQueue`.
4. Create the packages:
   - `model`
   - `service`
   - `main`
5. Create the seven Java classes according to the project structure.
6. Add the respective source code.
7. Open `MediQueue.java`.
8. Run the application using **Run As → Java Application**.

## 10. Sample Doctors

| Doctor ID | Doctor Name | Specialization |
|---|---|---|
| D101 | Ravi Kumar | General Physician |
| D102 | Suresh Reddy | Cardiologist |

## 11. Limitations

- Data is stored only in memory.
- Records are lost when the application terminates.
- No database connection is implemented.
- No login or authentication system.
- The application runs through a console interface.

## 12. Future Enhancements

- Integrate MySQL using JDBC.
- Add patient and doctor login.
- Implement appointment cancellation and rescheduling.
- Add emergency patient priority.
- Store patient history.
- Develop a graphical user interface.

## 13. Learning Outcomes

Through this project, I gained practical knowledge of:

- Java Object-Oriented Programming.
- Class and object relationships.
- Inheritance and polymorphism.
- ArrayList and Queue collections.
- Real-world problem-solving.
- Implementing appointment and queue management logic.

## 14. Author

**Project Name:** MediQueue  
**Project Type:** Java Mini Project  
**Programming Language:** Java  
**Application Type:** Console-Based Application  
**Development Environment:** Eclipse IDE

---

*Note: MediQueue is an educational mini project developed to demonstrate Core Java and Object-Oriented Programming concepts. It is not intended for real hospital operations.*
