import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class VCDatabase {

    static String url = "jdbc:mysql://localhost:3306/vcrts_db?useTimezone=true&serverTimezone=UTC";
    static String username = "root";

    static String passwordFile = "db_password.txt";

    // Reads the the MySQL password txt file
    private static String readPassword() throws IOException {
        File file = new File(passwordFile);

        if (!file.exists()) {
            throw new IOException("Put your MySQL password in " + passwordFile);
        }

        Scanner input = new Scanner(file);
        String password = "";

        if (input.hasNextLine()) {
            password = input.nextLine().trim();
        }

        input.close();
        return password;
    }

    // Connection to the database
    static Connection connect() throws SQLException, IOException {
        return DriverManager.getConnection(url, username, readPassword());
    }

    // Joanna - Inserts an accepted vehicle into the vehicles table
    public static void insertVehicle(String submitTime, String ownerID, String licensePlate,
                                     String vehicleModel, String vehicleType, String residencyTime)
                                     throws SQLException, IOException {

        Connection connection = connect();

        String sql = "INSERT INTO vehicles "
                + "(submit_time, owner_id, license_plate, vehicle_model, vehicle_type, residency_time) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        // Each value gets filled in
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setString(1, submitTime);
        statement.setString(2, ownerID);
        statement.setString(3, licensePlate);
        statement.setString(4, vehicleModel);
        statement.setString(5, vehicleType);
        statement.setString(6, residencyTime);

        int row = statement.executeUpdate();

        if (row > 0) {
            System.out.println("Vehicle was inserted!");
        }

        connection.close();
    }

    // Joanna - Adds an accepted job to the jobs table
    public static void insertJob(String jobID, String submitTime, String clientID, String jobDuration, String jobDeadline, int jobPriority) throws SQLException, IOException {
        Connection connection = connect();

        String sql = "INSERT INTO jobs (job_id, submit_time, client_id, job_duration, job_deadline, job_priority) VALUES (?, ?, ?, ?, ?, ?)";

        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setString(1, jobID);
        statement.setString(2, submitTime);
        statement.setString(3, clientID);
        statement.setString(4, jobDuration);
        statement.setString(5, jobDeadline);
        statement.setInt(6, jobPriority);

        int row = statement.executeUpdate();
        if (row > 0) {
            System.out.println("Job was inserted!");
        }
        connection.close();
    }

    // Deletes a job from the jobs table
    public static void deleteJob(String jobID) throws SQLException, IOException {
        Connection connection = connect();

        PreparedStatement statement = connection.prepareStatement("DELETE FROM jobs WHERE job_id = ?");
        statement.setString(1, jobID);
        statement.executeUpdate();

        connection.close();
    }
}
