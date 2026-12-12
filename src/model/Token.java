
package model;

public class Token {

    private String tokenNumber;
    private String appointmentId;
    private String patientId;
    private String doctorId;

    public Token(String tokenNumber,
                 String appointmentId,
                 String patientId,
                 String doctorId) {

        this.tokenNumber = tokenNumber;
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.doctorId = doctorId;
    }

    public String getTokenNumber() {
        return tokenNumber;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public void displayToken() {

        System.out.println("\n========== PATIENT TOKEN ==========");
        System.out.println("Token Number   : " + tokenNumber);
        System.out.println("Appointment ID : " + appointmentId);
        System.out.println("Patient ID     : " + patientId);
        System.out.println("Doctor ID      : " + doctorId);
        System.out.println("===================================");
    }
}
