/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.hospitalpatientadmissionsystem;

import java.util.Scanner;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Student
 */
public class HospitalPatientAdmissionSystemTest {
    
    public HospitalPatientAdmissionSystemTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of main method, of class HospitalPatientAdmissionSystem.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        HospitalPatientAdmissionSystem.main(args);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of registerPatient method, of class HospitalPatientAdmissionSystem.
     */
    @Test
    public void testRegisterPatient() {
        System.out.println("registerPatient");
        Scanner input = null;
        Hospital hospital = null;
        HospitalPatientAdmissionSystem.registerPatient(input, hospital);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of searchPatient method, of class HospitalPatientAdmissionSystem.
     */
    @Test
    public void testSearchPatient() {
        System.out.println("searchPatient");
        Scanner input = null;
        Hospital hospital = null;
        HospitalPatientAdmissionSystem.searchPatient(input, hospital);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of updatePatient method, of class HospitalPatientAdmissionSystem.
     */
    @Test
    public void testUpdatePatient() {
        System.out.println("updatePatient");
        Scanner input = null;
        Hospital hospital = null;
        HospitalPatientAdmissionSystem.updatePatient(input, hospital);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of deletePatient method, of class HospitalPatientAdmissionSystem.
     */
    @Test
    public void testDeletePatient() {
        System.out.println("deletePatient");
        Scanner input = null;
        Hospital hospital = null;
        HospitalPatientAdmissionSystem.deletePatient(input, hospital);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of allocateBed method, of class HospitalPatientAdmissionSystem.
     */
    @Test
    public void testAllocateBed() {
        System.out.println("allocateBed");
        Scanner input = null;
        Hospital hospital = null;
        HospitalPatientAdmissionSystem.allocateBed(input, hospital);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of releaseBed method, of class HospitalPatientAdmissionSystem.
     */
    @Test
    public void testReleaseBed() {
        System.out.println("releaseBed");
        Scanner input = null;
        Hospital hospital = null;
        HospitalPatientAdmissionSystem.releaseBed(input, hospital);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of displayReports method, of class HospitalPatientAdmissionSystem.
     */
    @Test
    public void testDisplayReports() {
        System.out.println("displayReports");
        Hospital hospital = null;
        HospitalPatientAdmissionSystem.displayReports(hospital);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
