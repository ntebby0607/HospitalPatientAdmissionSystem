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
public class PatientTest {

    private Patient patient;

    public PatientTest() {
    }

    @BeforeAll
    public static void setUpClass() {
        System.out.println("Starting Patient Tests");
    }

    @AfterAll
    public static void tearDownClass() {
        System.out.println("Patient Tests Finished");
    }

    @BeforeEach
    public void setUp() {

        patient = new Patient(
                "P001",
                "John",
                "Doe",
                30,
                "Male",
                "Flu",
                PatientCategory.INPATIENT
        );
    }

    @AfterEach
    public void tearDown() {
        patient = null;
    }

    // TEST SETTERS

    @Test
    public void testSetFirstName() {

        patient.setFirstName("Peter");

        assertEquals("Peter", patient.getFirstName());
    }

    @Test
    public void testSetLastName() {

        patient.setLastName("Smith");

        assertEquals("Smith", patient.getLastName());
    }

    @Test
    public void testSetAge() {

        patient.setAge(45);

        assertEquals(45, patient.getAge());
    }

    @Test
    public void testSetGender() {

        patient.setGender("Female");

        assertEquals("Female", patient.getGender());
    }

    @Test
    public void testSetMedicalCondition() {

        patient.setMedicalCondition("Headache");

        assertEquals(
                "Headache",
                patient.getMedicalCondition()
        );
    }

    @Test
    public void testSetCategory() {

        patient.setCategory(PatientCategory.EMERGENCY);

        assertEquals(
                PatientCategory.EMERGENCY,
                patient.getCategory()
        );
    }

    // TEST GETTERS

    @Test
    public void testGetPatientID() {

        assertEquals(
                "P001",
                patient.getPatientID()
        );
    }

    @Test
    public void testGetFirstName() {

        assertEquals(
                "John",
                patient.getFirstName()
        );
    }

    @Test
    public void testGetLastName() {

        assertEquals(
                "Doe",
                patient.getLastName()
        );
    }

    @Test
    public void testGetAge() {

        assertEquals(
                30,
                patient.getAge()
        );
    }

    @Test
    public void testGetGender() {

        assertEquals(
                "Male",
                patient.getGender()
        );
    }

    @Test
    public void testGetMedicalCondition() {

        assertEquals(
                "Flu",
                patient.getMedicalCondition()
        );
    }

    @Test
    public void testGetCategory() {

        assertEquals(
                PatientCategory.INPATIENT,
                patient.getCategory()
        );
    }

    // TEST DISPLAY METHOD

    @Test
    public void testDisplayPatientDetails() {

        assertDoesNotThrow(() -> {
            patient.displayPatientDetails();
        });
    }
}