
package main;

import java.util.Scanner;

import service.HospitalManager;

public class MediQueue {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HospitalManager hospital = new HospitalManager();

        int choice;

        do {

            System.out.println("\n====================================");
            System.out.println("       MEDIQUEUE HOSPITAL SYSTEM");
            System.out.println("====================================");

            System.out.println("1. Register Patient");
            System.out.println("2. View Patients");
            System.out.println("3. View Doctors");
            System.out.println("4. Book Appointment");
            System.out.println("5. Patient Check-In");
            System.out.println("6. Check Queue Position");
            System.out.println("7. View Waiting List");
            System.out.println("8. Doctor - Call Next Patient");
            System.out.println("9. Doctor - Complete Consultation");
            System.out.println("10. View Appointments");
            System.out.println("0. Exit");

            System.out.print("\nEnter your choice: ");

            while (!sc.hasNextInt()) {
                System.out.print("Enter a valid number: ");
                sc.nextLine();
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.println("\n--- Patient Registration ---");

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age;

                    while (!sc.hasNextInt()) {
                        System.out.print("Enter a valid age: ");
                        sc.nextLine();
                    }

                    age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Phone Number: ");
                    String phone = sc.nextLine();

                    System.out.print("Enter Address: ");
                    String address = sc.nextLine();

                    if (name.isBlank() || age <= 0 ||
                        !phone.matches("[0-9]{10}") ||
                        address.isBlank()) {

                        System.out.println("Invalid patient details!");
                        break;
                    }

                    hospital.registerPatient(
                        name, age, phone, address
                    );

                    break;

                case 2:

                    hospital.viewPatients();

                    break;

                case 3:

                    hospital.viewDoctors();

                    break;

                case 4:

                    System.out.print("Enter Patient ID: ");
                    String patientId = sc.nextLine();

                    System.out.print("Enter Doctor ID: ");
                    String doctorId = sc.nextLine();

                    System.out.print("Enter Appointment Date (DD-MM-YYYY): ");
                    String date = sc.nextLine();

                    System.out.print("Enter Appointment Time: ");
                    String time = sc.nextLine();

                    hospital.bookAppointment(
                        patientId, doctorId, date, time
                    );

                    break;

                case 5:

                    System.out.print("Enter Appointment ID: ");
                    String checkInId = sc.nextLine();

                    hospital.checkInPatient(checkInId);

                    break;

                case 6:

                    System.out.print("Enter Appointment ID: ");
                    String queueId = sc.nextLine();

                    hospital.checkQueuePosition(queueId);

                    break;

                case 7:

                    System.out.print("Enter Doctor ID: ");
                    String waitingDoctorId = sc.nextLine();

                    hospital.viewWaitingList(waitingDoctorId);

                    break;

                case 8:

                    System.out.print("Enter Doctor ID: ");
                    String callingDoctorId = sc.nextLine();

                    hospital.callNextPatient(callingDoctorId);

                    break;

                case 9:

                    System.out.print("Enter Doctor ID: ");
                    String completingDoctorId = sc.nextLine();

                    System.out.print("Enter Consultation Notes: ");
                    String notes = sc.nextLine();

                    hospital.completeConsultation(
                        completingDoctorId, notes
                    );

                    break;

                case 10:

                    hospital.viewAppointments();

                    break;

                case 0:

                    System.out.println("Thank you for using MediQueue!");

                    break;

                default:

                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        sc.close();
    }
}
