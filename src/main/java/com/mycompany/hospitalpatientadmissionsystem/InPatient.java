/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospitalpatientadmissionsystem;

/**
 *
 * @author Ntebaleng
 */
public class InPatient extends Patient {
    private int bedNumber;

    //constructor
    public InPatient(String patientID, String firstName, String lastName,
                     int age, String gender, String medicalCondition,
                     int bedNumber) {

        super(patientID, firstName, lastName, age, gender,
              medicalCondition, PatientCategory.INPATIENT);

        this.bedNumber = bedNumber;
    }

   //setter
    public void setBedNumber(int bedNumber) {
        this.bedNumber = bedNumber;
    }
    
    //getter
     public int getBedNumber() {
        return bedNumber;
    }

    @Override
    public void displayPatientDetails() {
        super.displayPatientDetails();
        System.out.println("Bed Number: " + bedNumber);
    }
}
