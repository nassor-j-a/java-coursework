package main.java.tutorial19.exercise03hospitalemergencyroom;

public class Main {

    public static void main(String[] args) {

        EmergencyRoom emergencyRoom = new EmergencyRoom();

        // Register patients
        emergencyRoom.newPatient("Ahmed", 4);
        emergencyRoom.newPatient("Sara", 1);
        emergencyRoom.newPatient("Omar", 3);
        emergencyRoom.newPatient("Mona", 6);
        emergencyRoom.newPatient("Youssef", 3);

        System.out.println("Patients waiting: "
                + emergencyRoom.numberOfPatients());

        // Serve patients according to severity
        System.out.println("\nPATIENTS ENTERING THE EMERGENCY ROOM:");

        while (!emergencyRoom.isEmpty()) {

            Patient patient = emergencyRoom.nextPatient();

            System.out.println(patient);
        }

        // Check the queue after all patients have been served
        System.out.println("\nPatients waiting: "
                + emergencyRoom.numberOfPatients());

        // Test an empty emergency room
        System.out.println("Next patient: "
                + emergencyRoom.nextPatient());
    }
}