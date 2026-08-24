package com.mycompany.hospitalpatientadmissionsystem;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Oreneile
 */
public class InPatientTest {

    private InPatient patient;

    public InPatientTest() {
    }

    @BeforeAll
    public static void setUpClass() {
        System.out.println("Starting InPatient Tests");
    }

    @AfterAll
    public static void tearDownClass() {
        System.out.println("InPatient Tests Finished");
    }

    @BeforeEach
    public void setUp() {

        patient = new InPatient(
                "P001",
                "John",
                "Doe",
                30,
                "Male",
                "Flu",
                10
        );
    }

    @AfterEach
    public void tearDown() {
        patient = null;
    }

    /**
     * Test of setBedNumber method.
     */
    @Test
    public void testSetBedNumber() {

        System.out.println("Testing setBedNumber");

        patient.setBedNumber(20);

        assertEquals(
                20,
                patient.getBedNumber()
        );
    }

    /**
     * Test of getBedNumber method.
     */
    @Test
    public void testGetBedNumber() {

        System.out.println("Testing getBedNumber");

        assertEquals(
                10,
                patient.getBedNumber()
        );
    }

    /**
     * Test changing the bed number.
     */
    @Test
    public void testChangeBedNumber() {

        System.out.println("Testing changeBedNumber");

        patient.setBedNumber(25);

        assertEquals(
                25,
                patient.getBedNumber()
        );
    }

    /**
     * Test that InPatient has the correct patient ID.
     */
    @Test
    public void testGetPatientID() {

        System.out.println("Testing getPatientID");

        assertEquals(
                "P001",
                patient.getPatientID()
        );
    }

    /**
     * Test that InPatient has the correct first name.
     */
    @Test
    public void testGetFirstName() {

        System.out.println("Testing getFirstName");

        assertEquals(
                "John",
                patient.getFirstName()
        );
    }

    /**
     * Test that InPatient has the correct last name.
     */
    @Test
    public void testGetLastName() {

        System.out.println("Testing getLastName");

        assertEquals(
                "Doe",
                patient.getLastName()
        );
    }

    /**
     * Test that InPatient automatically has the INPATIENT category.
     */
    @Test
    public void testPatientCategory() {

        System.out.println("Testing patient category");

        assertEquals(
                PatientCategory.INPATIENT,
                patient.getCategory()
        );
    }

    /**
     * Test of displayPatientDetails method.
     */
    @Test
    public void testDisplayPatientDetails() {

        System.out.println("Testing displayPatientDetails");

        assertDoesNotThrow(() -> {
            patient.displayPatientDetails();
        });
    }
}