/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospitalpatientadmissionsystem;

/**
 *
 * @author Ntebaleng
 */

import java.util.ArrayList;

public class Hospital {

    private ArrayList<Patient> patients;
    private BedManagementLayout bedManagement;

    public Hospital() {

        patients = new ArrayList<>();
        bedManagement = new BedManagementLayout();
    }

    // PATIENT MANAGEMENT

    public boolean registerPatient(Patient patient) {

        if (searchPatient(patient.getPatientID()) != null) {
            return false;
        }

        patients.add(patient);

        return true;
    }

    public Patient searchPatient(String patientID) {

        for (Patient patient : patients) {

            if (patient.getPatientID().equalsIgnoreCase(patientID)) {
                return patient;
            }
        }

        return null;
    }

    public boolean updatePatient(
            String patientID,
            String firstName,
            String lastName,
            int age,
            String gender,
            String medicalCondition,
            PatientCategory category) {

        Patient patient = searchPatient(patientID);

        if (patient == null) {
            return false;
        }

        patient.setFirstName(firstName);
        patient.setLastName(lastName);
        patient.setAge(age);
        patient.setGender(gender);
        patient.setMedicalCondition(medicalCondition);
        patient.setCategory(category);

        return true;
    }

    public boolean deletePatient(String patientID) {

        Patient patient = searchPatient(patientID);

        if (patient == null) {
            return false;
        }

        patients.remove(patient);

        return true;
    }

    public void displayAllPatients() {

        if (patients.isEmpty()) {

            System.out.println("No patients registered.");
            return;
        }

        for (Patient patient : patients) {

            System.out.println("-------------------------");
            patient.displayPatientDetails();
        }
    }

    public int getTotalPatients() {

        return patients.size();
    }

    // BED MANAGEMENT

    public boolean allocateBed(String patientID) {

        return bedManagement.allocateBed(patientID);
    }

    public boolean releaseBed(String patientID) {

        return bedManagement.releaseBed(patientID);
    }

    public void displayAvailableBeds() {

        bedManagement.displayAvailableBeds();
    }

    public void displayOccupiedBeds() {

        bedManagement.displayOccupiedBeds();
    }

    public int getAvailableBeds() {

        return bedManagement.getAvailableBeds();
    }

    public int getOccupiedBeds() {

        return bedManagement.getOccupiedBeds();
    }

    public int getTotalBeds() {

        return bedManagement.getTotalBeds();
    }

    public double getOccupancyPercentage() {

        return bedManagement.getOccupancyPercentage();
    }
}
