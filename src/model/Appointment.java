
package model;

public class Appointment {

    private String appointmentId;

    private Patient patient;
    private Doctor doctor;

    private String appointmentDate;
    private String appointmentTime;

    private String status;

    private Token token;

    private String consultationNotes;

    public Appointment(String appointmentId,
                       Patient patient,
                       Doctor doctor,
                       String appointmentDate,
                       String appointmentTime) {

        this.appointmentId = appointmentId;
        this.patient = patient;
        this.doctor = doctor;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;

        this.status = "BOOKED";
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public String getAppointmentDate() {
        return appointmentDate;
    }

    public String getAppointmentTime() {
        return appointmentTime;
    }

    public String getStatus() {
        return status;
    }

    public Token getToken() {
        return token;
    }

    public String getConsultationNotes() {
        return consultationNotes;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setToken(Token token) {
        this.token = token;
    }

    public void setConsultationNotes(String notes) {
        this.consultationNotes = notes;
    }

    public void displayAppointment() {

        System.out.println("--------------------------------");
        System.out.println("Appointment ID : " + appointmentId);
        System.out.println("Patient        : " + patient.getName());
        System.out.println("Doctor         : " + doctor.getName());
        System.out.println("Date           : " + appointmentDate);
        System.out.println("Time           : " + appointmentTime);
        System.out.println("Status         : " + status);

        if (token != null) {
            System.out.println("Token          : " + token.getTokenNumber());
        }

        System.out.println("--------------------------------");
    }
}
