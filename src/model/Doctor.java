
package model;

import java.util.LinkedList;
import java.util.Queue;

public class Doctor extends Person {

    private String doctorId;
    private String specialization;

    private Queue<Appointment> waitingQueue;

    private Appointment currentAppointment;

    public Doctor(String doctorId, String name,
                   int age, String phoneNumber,
                   String address, String specialization) {

        super(name, age, phoneNumber, address);

        this.doctorId = doctorId;
        this.specialization = specialization;

        waitingQueue = new LinkedList<>();
    }

    public String getDoctorId() {
        return doctorId;
    }

    public String getSpecialization() {
        return specialization;
    }

    public Queue<Appointment> getWaitingQueue() {
        return waitingQueue;
    }

    public Appointment getCurrentAppointment() {
        return currentAppointment;
    }

    public void addToQueue(Appointment appointment) {
        waitingQueue.add(appointment);
    }

    public Appointment callNextPatient() {

        if (currentAppointment != null) {
            return null;
        }

        currentAppointment = waitingQueue.poll();

        if (currentAppointment != null) {
            currentAppointment.setStatus("CONSULTING");
        }

        return currentAppointment;
    }

    public void completeCurrentAppointment(String notes) {

        if (currentAppointment != null) {

            currentAppointment.setConsultationNotes(notes);

            currentAppointment.setStatus("COMPLETED");

            currentAppointment = null;
        }
    }

    @Override
    public void displayDetails() {

        System.out.println("--------------------------------");
        System.out.println("Doctor ID      : " + doctorId);
        System.out.println("Doctor Name    : " + getName());
        System.out.println("Specialization : " + specialization);
        System.out.println("Phone          : " + getPhoneNumber());
        System.out.println("--------------------------------");
    }
}
