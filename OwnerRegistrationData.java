/* Project: VCRTS
 * Class: OwnerRegistrationData.java
 * Author: Ben, Zohaib, Joanna, Felix
 * Date: November 29, 2026
 * Holds and checks an Owner's vehicle information before it is sent to the VC Controller.
 */
public class OwnerRegistrationData {

    // Zohaib - Owner information
    private String ownerID;
    private String plate;
    private String model;
    private String type;

    // Zohaib - Residency time as text, like "2 hours 30 minutes"
    private String residencyTime;

    // Constructor
    public OwnerRegistrationData(
            String ownerID,
            String plate,
            String model,
            String type,
            String residencyTime) {

        this.ownerID = ownerID;
        this.plate = plate;
        this.model = model;
        this.type = type;
        this.residencyTime = residencyTime;
    }

    // Check Owner information
    public boolean isValid() {

        if (ownerID == null || ownerID.trim().isEmpty()) {
            return false;
        }

        if (plate == null || plate.trim().isEmpty()) {
            return false;
        }

        if (model == null || model.trim().isEmpty()) {
            return false;
        }

        if (type == null || type.trim().isEmpty()) {
            return false;
        }

        if (residencyTime == null || residencyTime.trim().isEmpty()) {
            return false;
        }

        return true;
    }

    // Prepare Owner information for server
    public String getRecord() {

        String record = "";

        record += "Owner ID: " + ownerID.trim() + "\n";
        record += "License Plate: " + plate.trim() + "\n";
        record += "Vehicle Model: " + model.trim() + "\n";
        record += "Vehicle Type: " + type.trim() + "\n";
        record += "Residency Time: " + residencyTime.trim() + "\n";

        return record;
    }
}
