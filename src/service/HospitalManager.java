
package service;

import java.util.ArrayList;
import java.util.Queue;

import model.Patient;
import model.Doctor;
import model.Appointment;
import model.Token;

public class HospitalManager {

    private ArrayList<Patient> patients = new ArrayList<>();

    private ArrayList<Doctor> doctors = new ArrayList<>();

    private ArrayList<Appointment> appointments = new ArrayList<>();

    private int patientCounter = 1001;
    private int appointmentCounter = 2001;
    private int tokenCounter = 1;

    // Initialize hospital doctors
    public HospitalManager() {

        doctors.add(new Doctor(
            "D101", "Ravi Kumar", 45,
            "9876543210", "Hyderabad", "General Physician"
        ));

        doctors.add(new Doctor(
            "D102", "Suresh Reddy", 50,
            "9876543211", "Hyderabad", "Cardiologist"
        ));
    }

    // 1. Patient Registration
    public void registerPatient(String name, int age,
                                String phone, String address) {

        String patientId = "P" + patientCounter++;

        Patient patient = new Patient(
            patientId, name, age, phone, address
        );

        patients.add(patient);

        System.out.println("\nPatient registered successfully!");
        System.out.println("Your Patient ID: " + patientId);
    }

    // 2. Search Patient
    public Patient findPatient(String patientId) {

        for (Patient patient : patients) {

            if (patient.getPatientId().equalsIgnoreCase(patientId)) {
                return patient;
            }
        }

        return null;
    }

    // 3. Display Patients
    public void viewPatients() {

        if (patients.isEmpty()) {
            System.out.println("No patients registered.");
            return;
        }

        for (Patient patient : patients) {
            patient.displayDetails();
        }
    }

    // 4. Find Doctor
    public Doctor findDoctor(String doctorId) {

        for (Doctor doctor : doctors) {

            if (doctor.getDoctorId().equalsIgnoreCase(doctorId)) {
                return doctor;
            }
        }

        return null;
    }

    // 5. Display Doctors
    public void viewDoctors() {

        for (Doctor doctor : doctors) {
            doctor.displayDetails();
        }
    }

    // 6. Check Doctor Slot Availability
    private boolean isSlotAvailable(Doctor doctor,
                                    String date, String time) {

        for (Appointment appointment : appointments) {

            if (appointment.getDoctor().getDoctorId()
                    .equalsIgnoreCase(doctor.getDoctorId())
                && appointment.getAppointmentDate().equalsIgnoreCase(date)
                && appointment.getAppointmentTime().equalsIgnoreCase(time)
                && !appointment.getStatus().equals("CANCELLED")) {

                return false;
            }
        }

        return true;
    }

    // 7. Book Appointment
    public void bookAppointment(String patientId,
                                String doctorId,
                                String date,
                                String time) {

        Patient patient = findPatient(patientId);

        if (patient == null) {
            System.out.println("Patient not found!");
            return;
        }

        Doctor doctor = findDoctor(doctorId);

        if (doctor == null) {
            System.out.println("Doctor not found!");
            return;
        }

        if (!isSlotAvailable(doctor, date, time)) {
            System.out.println("This doctor slot is already booked!");
            return;
        }

        String appointmentId = "A" + appointmentCounter++;

        Appointment appointment = new Appointment(
            appointmentId, patient, doctor, date, time
        );

        appointments.add(appointment);

        System.out.println("\nAppointment booked successfully!");
        System.out.println("Appointment ID: " + appointmentId);
    }

    // 8. Find Appointment
    private Appointment findAppointment(String appointmentId) {

        for (Appointment appointment : appointments) {

            if (appointment.getAppointmentId()
                    .equalsIgnoreCase(appointmentId)) {
                return appointment;
            }
        }

        return null;
    }

    // 9. Patient Check-In and Token Generation
    public void checkInPatient(String appointmentId) {

        Appointment appointment = findAppointment(appointmentId);

        if (appointment == null) {
            System.out.println("Appointment not found!");
            return;
        }

        if (!appointment.getStatus().equals("BOOKED")) {
            System.out.println("Patient cannot check in. Current status: "
                               + appointment.getStatus());
            return;
        }

        appointment.setStatus("ARRIVED");

        String tokenNumber = "T" + tokenCounter++;

        Token token = new Token(
            tokenNumber,
            appointment.getAppointmentId(),
            appointment.getPatient().getPatientId(),
            appointment.getDoctor().getDoctorId()
        );

        appointment.setToken(token);

        appointment.getDoctor().addToQueue(appointment);

        System.out.println("\nPatient checked in successfully!");

        token.displayToken();
    }

    // 10. Check Queue Position
    public void checkQueuePosition(String appointmentId) {

        Appointment appointment = findAppointment(appointmentId);

        if (appointment == null) {
            System.out.println("Appointment not found!");
            return;
        }

        if (appointment.getStatus().equals("CONSULTING")) {
            System.out.println("Your consultation is in progress.");
            return;
        }

        if (!appointment.getStatus().equals("ARRIVED")) {
            System.out.println("Patient is not in the waiting queue.");
            return;
        }

        Queue<Appointment> queue =
            appointment.getDoctor().getWaitingQueue();

        int position = 0;

        for (Appointment current : queue) {

            position++;

            if (current.getAppointmentId().equalsIgnoreCase(appointmentId)) {

                System.out.println("Patients ahead of you: "
                                   + (position - 1));

                System.out.println("Your queue position: " + position);

                return;
            }
        }

        System.out.println("Patient is not currently in the waiting queue.");
    }

    // 11. View Doctor Waiting List
    public void viewWaitingList(String doctorId) {

        Doctor doctor = findDoctor(doctorId);

        if (doctor == null) {
            System.out.println("Doctor not found!");
            return;
        }

        Queue<Appointment> queue = doctor.getWaitingQueue();

        if (queue.isEmpty()) {
            System.out.println("No patients waiting.");
            return;
        }

        System.out.println("\nWaiting list for Dr. " + doctor.getName());

        int position = 1;

        for (Appointment appointment : queue) {

            System.out.println(
                position++ + ". " +
                appointment.getPatient().getName() +
                " | Token: " +
                appointment.getToken().getTokenNumber()
            );
        }
    }

    // 12. Doctor Calls Next Patient
    public void callNextPatient(String doctorId) {

        Doctor doctor = findDoctor(doctorId);

        if (doctor == null) {
            System.out.println("Doctor not found!");
            return;
        }

        Appointment appointment = doctor.callNextPatient();

        if (appointment == null) {

            if (doctor.getCurrentAppointment() != null) {
                System.out.println("Complete the current consultation first.");
            } else {
                System.out.println("No patients in the waiting queue.");
            }

            return;
        }

        System.out.println("\nNext patient called!");

        appointment.getPatient().displayDetails();
        appointment.displayAppointment();
    }

    // 13. Complete Consultation
    public void completeConsultation(String doctorId, String notes) {

        Doctor doctor = findDoctor(doctorId);

        if (doctor == null) {
            System.out.println("Doctor not found!");
            return;
        }

        if (doctor.getCurrentAppointment() == null) {
            System.out.println("No active consultation!");
            return;
        }

        doctor.completeCurrentAppointment(notes);

        System.out.println("Consultation completed successfully!");
    }

    // 14. View All Appointments
    public void viewAppointments() {

        if (appointments.isEmpty()) {
            System.out.println("No appointments found.");
            return;
        }

        for (Appointment appointment : appointments) {
            appointment.displayAppointment();
        }
    }
}
