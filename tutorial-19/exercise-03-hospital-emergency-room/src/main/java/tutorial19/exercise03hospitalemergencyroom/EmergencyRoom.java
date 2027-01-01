package main.java.tutorial19.exercise03hospitalemergencyroom;

import java.util.PriorityQueue;

public class EmergencyRoom {

    private PriorityQueue<Patient> patients;
    private long arrivalCounter;

    // Constructor
    public EmergencyRoom() {
        patients = new PriorityQueue<>();
        arrivalCounter = 0;
    }

    // Add a new patient
    public void newPatient(String n, int p) {

        Patient patient = new Patient(n, p, arrivalCounter);

        patients.add(patient);

        arrivalCounter++;
    }

    // Return and remove the next patient
    public Patient nextPatient() {

        return patients.poll();
    }

    // Check whether there are patients waiting
    public boolean isEmpty() {
        return patients.isEmpty();
    }

    // Return the number of waiting patients
    public int numberOfPatients() {
        return patients.size();
    }
}