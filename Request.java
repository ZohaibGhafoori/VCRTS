/* Project: VCRTS
 * Class: Request.java
 * Author: Ben, Zohaib, Joanna, Felix
 * Date: November 15, 2026
 * A request from an Owner or Client that waits for the VC Controller to accept or reject it.
 */
import java.io.DataOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.net.Socket;
import java.sql.SQLException;

public class Request {

    // "Owner" or "Client"
    private String userType;

    // The information to save
    private String record;

    // Connection to the sender
    private Socket socket;
    private DataOutputStream outputStream;

    public Request(String userType, String record, Socket socket, DataOutputStream outputStream) {
        this.userType = userType;
        this.record = record;
        this.socket = socket;
        this.outputStream = outputStream;
    }

    // Sends a message to the sender
    public void sendMessage(String message) {
        try {
            outputStream.writeUTF(message);
        } catch (IOException ex) {
            System.out.println("Could not send " + message + ": " + ex.getMessage());
        }
    }

    // Closes the connection to the sender
    public void close() {
        try {
            socket.close();
        } catch (IOException ex) {
            System.out.println("Could not close the connection: " + ex.getMessage());
        }
    }

    // Joanna - Finds the value after a label
    private String getValue(String label) {
        String[] lines = record.split("\n");

        for (int i = 0; i < lines.length; i++) {
            if (lines[i].startsWith(label + ": ")) {
                return lines[i].substring(label.length() + 2);
            }
        }

        return "";
    }

    // Joanna - gives the job a real ID when accepted (file and database use the same one)
    private void giveJobID() {
        if (userType.equals("Client") && record.contains("Job ID: Pending")) {
            record = record.replace("Job ID: Pending", "Job ID: " + Job.generateJobID());
        }
    }

    // Joanna - Inserts the request into the database
    public void saveToDatabase() throws SQLException, IOException {
        giveJobID();

        if (userType.equals("Owner")) {
            VCDatabase.insertVehicle(
                    getValue("Time"),
                    getValue("Owner ID"),
                    getValue("License Plate"),
                    getValue("Vehicle Model"),
                    getValue("Vehicle Type"),
                    getValue("Residency Time")
            );
        }
        else {
            // Joanna - client jobs go into the jobs table
            int priority = Integer.parseInt(getValue("Job Priority"));
            VCDatabase.insertJob(getValue("Job ID"), getValue("Time"), getValue("Client ID"), getValue("Job Duration"), getValue("Job Deadline"), priority);
        }
    }

    // Saves the request to the owner file or the client file
    public void saveToFile() throws IOException {
        String fileName = "client_transactions.txt";

        if (userType.equals("Owner")) {
            fileName = "owner_transactions.txt";
        }

        giveJobID();

        FileWriter writer = new FileWriter(fileName, true);
        writer.write(record);
        writer.close();
    }

    // Text shown in the requests list
    public String toString() {
        String[] lines = record.split("\n");
        String text = "";

        // Skip the time and the dashes
        for (int i = 1; i < lines.length - 1; i++) {
            if (i > 1) {
                text = text + ",  ";
            }
            text = text + lines[i];
        }

        return text;
    }
}
