
package model;

public class Patient extends Person {

    private String patientId;

    public Patient(String patientId, String name,
                   int age, String phoneNumber,
                   String address) {

        super(name, age, phoneNumber, address);

        this.patientId = patientId;
    }

    public String getPatientId() {
        return patientId;
    }

    @Override
    public void displayDetails() {

        System.out.println("--------------------------------");
        System.out.println("Patient ID : " + patientId);
        System.out.println("Name       : " + getName());
        System.out.println("Age        : " + getAge());
        System.out.println("Phone      : " + getPhoneNumber());
        System.out.println("Address    : " + getAddress());
        System.out.println("--------------------------------");
    }
}
