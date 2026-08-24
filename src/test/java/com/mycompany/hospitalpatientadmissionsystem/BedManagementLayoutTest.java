package com.mycompany.hospitalpatientadmissionsystem;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BedManagementLayoutTest {

    private BedManagementLayout bedManager;

    @BeforeEach
    public void setUp() {
        bedManager = new BedManagementLayout();
    }

    @AfterEach
    public void tearDown() {
        bedManager = null;
    }

    @Test
    public void testTotalBeds() {
        assertEquals(20, bedManager.getTotalBeds());
    }

    @Test
    public void testInitialAvailableBeds() {
        assertEquals(20, bedManager.getAvailableBeds());
    }

    @Test
    public void testInitialOccupiedBeds() {
        assertEquals(0, bedManager.getOccupiedBeds());
    }

    @Test
    public void testAllocateBed() {

        boolean result = bedManager.allocateBed("P001");

        assertTrue(result);
        assertEquals(1, bedManager.getOccupiedBeds());
        assertEquals(19, bedManager.getAvailableBeds());
    }

    @Test
    public void testAllocateMultipleBeds() {

        assertTrue(bedManager.allocateBed("P001"));
        assertTrue(bedManager.allocateBed("P002"));
        assertTrue(bedManager.allocateBed("P003"));

        assertEquals(3, bedManager.getOccupiedBeds());
        assertEquals(17, bedManager.getAvailableBeds());
    }

    @Test
    public void testReleaseBed() {

        bedManager.allocateBed("P001");

        assertEquals(1, bedManager.getOccupiedBeds());

        boolean result = bedManager.releaseBed("P001");

        assertTrue(result);
        assertEquals(0, bedManager.getOccupiedBeds());
        assertEquals(20, bedManager.getAvailableBeds());
    }

    @Test
    public void testReleaseBedNotFound() {

        boolean result = bedManager.releaseBed("P999");

        assertFalse(result);
        assertEquals(0, bedManager.getOccupiedBeds());
        assertEquals(20, bedManager.getAvailableBeds());
    }

    @Test
    public void testAllBedsBecomeOccupied() {

        for (int i = 1; i <= 20; i++) {
            assertTrue(
                bedManager.allocateBed("P" + String.format("%03d", i))
            );
        }

        assertEquals(20, bedManager.getOccupiedBeds());
        assertEquals(0, bedManager.getAvailableBeds());
    }

    @Test
    public void testCannotAllocateMoreThan20Beds() {

        for (int i = 1; i <= 20; i++) {
            assertTrue(
                bedManager.allocateBed("P" + String.format("%03d", i))
            );
        }

        boolean result = bedManager.allocateBed("P021");

        assertFalse(result);
        assertEquals(20, bedManager.getOccupiedBeds());
        assertEquals(0, bedManager.getAvailableBeds());
    }

    @Test
    public void testOccupancyPercentageInitiallyZero() {

        assertEquals(
                0.0,
                bedManager.getOccupancyPercentage()
        );
    }

    @Test
    public void testOccupancyPercentageAfterOneBed() {

        bedManager.allocateBed("P001");

        assertEquals(
                5.0,
                bedManager.getOccupancyPercentage()
        );
    }

    @Test
    public void testOccupancyPercentageAfterTenBeds() {

        for (int i = 1; i <= 10; i++) {
            assertTrue(
                bedManager.allocateBed("P" + String.format("%03d", i))
            );
        }

        assertEquals(
                50.0,
                bedManager.getOccupancyPercentage()
        );
    }

    @Test
    public void testOccupancyPercentageFull() {

        for (int i = 1; i <= 20; i++) {
            assertTrue(
                bedManager.allocateBed("P" + String.format("%03d", i))
            );
        }

        assertEquals(
                100.0,
                bedManager.getOccupancyPercentage()
        );
    }

    @Test
    public void testBedCalculation() {

        int totalBeds = bedManager.getTotalBeds();
        int availableBeds = bedManager.getAvailableBeds();
        int occupiedBeds = bedManager.getOccupiedBeds();

        assertEquals(
                totalBeds,
                availableBeds + occupiedBeds
        );
    }

    @Test
    public void testAllocateAfterRelease() {

        bedManager.allocateBed("P001");

        assertEquals(19, bedManager.getAvailableBeds());

        bedManager.releaseBed("P001");

        assertEquals(20, bedManager.getAvailableBeds());

        assertTrue(bedManager.allocateBed("P002"));

        assertEquals(19, bedManager.getAvailableBeds());
        assertEquals(1, bedManager.getOccupiedBeds());
    }
}