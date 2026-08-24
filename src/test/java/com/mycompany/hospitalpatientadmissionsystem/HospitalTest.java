package com.mycompany.hospitalpatientadmissionsystem;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Orene
 */
public class HospitalTest {

    private Hospital hospital;

    public HospitalTest() {
    }

    @BeforeAll
    public static void setUpClass() {
        System.out.println("Starting Hospital Tests");
    }

    @AfterAll
    public static void tearDownClass() {
        System.out.println("Hospital Tests Finished");
    }

    @BeforeEach
    public void setUp() {
        hospital = new Hospital();
    }

    @AfterEach
    public void tearDown() {
        hospital = null;
    }

    @Test
    public void testRegisterPatient() {

        Patient patient = new Patient(
                "P001",
                "John",
                "Doe",
                30,
                "Male",
                "Flu",
                PatientCategory.INPATIENT
        );

        boolean result = hospital.registerPatient(patient);

        assertTrue(result);
        assertEquals(1, hospital.getTotalPatients());
    }

    @Test
    public void testRegisterDuplicatePatient() {

        Patient patient1 = new Patient(
                "P002",
                "Jane",
                "Smith",
                25,
                "Female",
                "Headache",
                PatientCategory.OUTPATIENT
        );

        Patient patient2 = new Patient(
                "P002",
                "Mary",
                "Jones",
                35,
                "Female",
                "Fever",
                PatientCategory.EMERGENCY
        );

        assertTrue(hospital.registerPatient(patient1));

        assertFalse(hospital.registerPatient(patient2));

        assertEquals(1, hospital.getTotalPatients());
    }

    @Test
    public void testSearchPatient() {

        Patient patient = new Patient(
                "P003",
                "Peter",
                "Williams",
                40,
                "Male",
                "Back Pain",
                PatientCategory.INPATIENT
        );

        hospital.registerPatient(patient);

        Patient result = hospital.searchPatient("P003");

        assertNotNull(result);
        assertEquals("P003", result.getPatientID());
        assertEquals("Peter", result.getFirstName());
        assertEquals("Williams", result.getLastName());
    }

    @Test
    public void testSearchPatientNotFound() {

        Patient result = hospital.searchPatient("P999");

        assertNull(result);
    }

    @Test
    public void testUpdatePatient() {

        Patient patient = new Patient(
                "P004",
                "Sarah",
                "Brown",
                35,
                "Female",
                "Fever",
                PatientCategory.OUTPATIENT
        );

        hospital.registerPatient(patient);

        boolean result = hospital.updatePatient(
                "P004",
                "Sarah",
                "Johnson",
                36,
                "Female",
                "Flu",
                PatientCategory.INPATIENT
        );

        assertTrue(result);

        Patient updated = hospital.searchPatient("P004");

        assertEquals("Sarah", updated.getFirstName());
        assertEquals("Johnson", updated.getLastName());
        assertEquals(36, updated.getAge());
        assertEquals("Female", updated.getGender());
        assertEquals("Flu", updated.getMedicalCondition());
        assertEquals(
                PatientCategory.INPATIENT,
                updated.getCategory()
        );
    }

    @Test
    public void testUpdatePatientNotFound() {

        boolean result = hospital.updatePatient(
                "P999",
                "Test",
                "Patient",
                20,
                "Male",
                "None",
                PatientCategory.OUTPATIENT
        );

        assertFalse(result);
    }

    @Test
    public void testDeletePatient() {

        Patient patient = new Patient(
                "P005",
                "David",
                "Davis",
                50,
                "Male",
                "Pneumonia",
                PatientCategory.INPATIENT
        );

        hospital.registerPatient(patient);

        assertEquals(1, hospital.getTotalPatients());

        boolean result = hospital.deletePatient("P005");

        assertTrue(result);
        assertEquals(0, hospital.getTotalPatients());
        assertNull(hospital.searchPatient("P005"));
    }

    @Test
    public void testDeletePatientNotFound() {

        boolean result = hospital.deletePatient("P999");

        assertFalse(result);
    }

    @Test
    public void testGetTotalPatients() {

        assertEquals(0, hospital.getTotalPatients());

        Patient patient = new Patient(
                "P006",
                "Emily",
                "Wilson",
                28,
                "Female",
                "Migraine",
                PatientCategory.OUTPATIENT
        );

        hospital.registerPatient(patient);

        assertEquals(1, hospital.getTotalPatients());
    }

    @Test
    public void testDisplayAllPatients() {

        Patient patient = new Patient(
                "P007",
                "Michael",
                "Miller",
                45,
                "Male",
                "Injury",
                PatientCategory.INPATIENT
        );

        hospital.registerPatient(patient);

        assertDoesNotThrow(() -> {
            hospital.displayAllPatients();
        });
    }

    @Test
    public void testGetTotalBeds() {

        int totalBeds = hospital.getTotalBeds();

        assertTrue(totalBeds >= 0);
    }

    @Test
    public void testGetAvailableBeds() {

        int availableBeds = hospital.getAvailableBeds();

        assertTrue(availableBeds >= 0);
    }

    @Test
    public void testGetOccupiedBeds() {

        int occupiedBeds = hospital.getOccupiedBeds();

        assertTrue(occupiedBeds >= 0);
    }

    @Test
    public void testBedCalculation() {

        int totalBeds = hospital.getTotalBeds();
        int availableBeds = hospital.getAvailableBeds();
        int occupiedBeds = hospital.getOccupiedBeds();

        assertEquals(
                totalBeds,
                availableBeds + occupiedBeds
        );
    }

    @Test
    public void testGetOccupancyPercentage() {

        double percentage = hospital.getOccupancyPercentage();

        assertTrue(percentage >= 0.0);
        assertTrue(percentage <= 100.0);
    }

    @Test
    public void testDisplayAvailableBeds() {

        assertDoesNotThrow(() -> {
            hospital.displayAvailableBeds();
        });
    }

    @Test
    public void testDisplayOccupiedBeds() {

        assertDoesNotThrow(() -> {
            hospital.displayOccupiedBeds();
        });
    }
}