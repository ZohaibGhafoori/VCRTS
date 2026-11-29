import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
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
}
