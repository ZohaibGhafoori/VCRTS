/* Project: VCRTS
 * Class: RequestSender.java
 * Author: Ben, Zohaib, Joanna, Felix
 * Date: November 15, 2026
 * Sends an Owner or Client request to the VC Controller on its own thread and shows the replies.
 */
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class RequestSender implements Runnable {

    // "Owner" or "Client"
    private String userType;

    // The information to save
    private String record;

    private JFrame window;

    public RequestSender(String userType, String record, JFrame window) {
        this.userType = userType;
        this.record = record;
        this.window = window;
    }

    public void run() {

        boolean received = false;

        try {
            // Connect to the server
            Socket socket = new Socket("localhost", VCServer.PORT);

            DataInputStream inputStream = new DataInputStream(socket.getInputStream());
            DataOutputStream outputStream = new DataOutputStream(socket.getOutputStream());

            // Send the user type and the data
            outputStream.writeUTF(userType);
            outputStream.writeUTF(record);

            // Wait for the server to say it has received it
            String message = inputStream.readUTF();

            if (message.equals("RECEIVED")) {
                received = true;
                showMessage("The VC Controller has received your request.");
            }

            // Wait for Accept or Reject
            message = inputStream.readUTF();

            if (message.equals("ACCEPTED")) {
                showMessage("Your request was accepted.");
            }
            else if (message.equals("REJECTED")) {
                showMessage("Your request was rejected.");
            }

            socket.close();

        } catch (IOException ex) {

            if (received) {
                showMessage("The VC Controller closed before it could respond.");
            }
            else {
                showMessage("Could not reach the VC Controller.");
            }
        }
    }

    // Shows a popup from the window's thread
    private void showMessage(String text) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                window.toFront();

                JOptionPane pane = new JOptionPane(text, JOptionPane.INFORMATION_MESSAGE);
                JDialog dialog = pane.createDialog(window, userType + " Request");
                dialog.setAlwaysOnTop(true);
                dialog.setVisible(true);
            }
        });
    }
}
