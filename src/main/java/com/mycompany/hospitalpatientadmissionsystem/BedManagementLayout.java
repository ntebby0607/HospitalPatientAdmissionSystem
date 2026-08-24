package com.mycompany.hospitalpatientadmissionsystem;

public class BedManagementLayout {

    // 4 rooms with 5 beds each
    String[][] rooms = new String[4][5];

    // Stores the Patient ID when a bed is occupied
    String[][] occupied = new String[4][5];

    // Constructor
    public BedManagementLayout() {

        // Give every bed a number
        for (int room = 0; room < rooms.length; room++) {

            for (int bed = 0; bed < rooms[room].length; bed++) {

                rooms[room][bed] = "Room "
                        + (room + 1)
                        + " - Bed "
                        + (bed + 1);

                occupied[room][bed] = null;
            }
        }
    }

    public boolean allocateBed(String patientID) {

        for (int room = 0; room < rooms.length; room++) {

            for (int bed = 0; bed < rooms[room].length; bed++) {

                // Check if bed is available
                if (occupied[room][bed] == null) {

                    occupied[room][bed] = patientID;

                    System.out.println(
                            "Bed allocated successfully."
                    );

                    System.out.println(
                            "Patient " + patientID
                            + " allocated to "
                            + rooms[room][bed]
                    );

                    return true;
                }
            }
        }

        // No beds available
        System.out.println("No beds are available.");

        return false;
    }


    public void displayAvailableBeds() {

        System.out.println("\n===== AVAILABLE BEDS =====");

        boolean available = false;

        for (int room = 0; room < rooms.length; room++) {

            for (int bed = 0; bed < rooms[room].length; bed++) {

                if (occupied[room][bed] == null) {

                    System.out.println(rooms[room][bed]);

                    available = true;
                }
            }
        }

        if (!available) {
            System.out.println("No beds are available.");
        }
    }


    public void displayOccupiedBeds() {

        System.out.println("\n===== OCCUPIED BEDS =====");

        boolean found = false;

        for (int room = 0; room < rooms.length; room++) {

            for (int bed = 0; bed < rooms[room].length; bed++) {

                if (occupied[room][bed] != null) {

                    System.out.println(
                            rooms[room][bed]
                            + " - Patient ID: "
                            + occupied[room][bed]
                    );

                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("No beds are occupied.");
        }
    }


    public boolean releaseBed(String patientID) {

        for (int room = 0; room < rooms.length; room++) {

            for (int bed = 0; bed < rooms[room].length; bed++) {

                if (patientID.equals(occupied[room][bed])) {

                    occupied[room][bed] = null;

                    System.out.println(
                            "Bed released successfully."
                    );

                    return true;
                }
            }
        }

        System.out.println(
                "No bed was found for Patient ID: " + patientID
        );

        return false;
    }

    public int getAvailableBeds() {

        int count = 0;

        for (int room = 0; room < rooms.length; room++) {

            for (int bed = 0; bed < rooms[room].length; bed++) {

                if (occupied[room][bed] == null) {
                    count++;
                }
            }
        }

        return count;
    }


    public int getOccupiedBeds() {

        int count = 0;

        for (int room = 0; room < rooms.length; room++) {

            for (int bed = 0; bed < rooms[room].length; bed++) {

                if (occupied[room][bed] != null) {
                    count++;
                }
            }
        }

        return count;
    }


    public int getTotalBeds() {

        return rooms.length * rooms[0].length;
    }


    public double getOccupancyPercentage() {

        return ((double) getOccupiedBeds()
                / getTotalBeds()) * 100;
    }
}