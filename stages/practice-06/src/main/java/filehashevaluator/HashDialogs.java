package filehashevaluator;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.UIManager;

public class HashDialogs {

    public static void main(String[] args) {
        // Set native system look and feel so windows match your OS
        try {

UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Fallback to default Java style if system look fails
        }

        // 1. Graphical File Selection
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Step 1: Select a file to hash");
        fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);

        int fileResponse = fileChooser.showOpenDialog(null);
        if (fileResponse != JFileChooser.APPROVE_OPTION) {
            JOptionPane.showMessageDialog(null, "No file selected. Exiting program.", "Cancelled", JOptionPane.WARNING_MESSAGE);
            return;
        }
        File selectedFile = fileChooser.getSelectedFile();

        // 2. Graphical Algorithm Selection Dropdown
        String[] algorithms = {"SHA-256", "MD5", "SHA-1", "SHA-512", "SHA-384"};
        String selectedAlgorithm = (String) JOptionPane.showInputDialog(
                null,
                "Step 2: Choose the hash algorithm to apply:",
                "Select Algorithm",
                JOptionPane.QUESTION_MESSAGE,
                null,
                algorithms, // The options array
                algorithms[0] // Default choice
        );

        // If user canceled the dropdown menu
        if (selectedAlgorithm == null) {
            JOptionPane.showMessageDialog(null, "No algorithm chosen. Exiting program.", "Cancelled", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 3. Calculate and display results
        try {
            String hashResult =
calculateFileHash(selectedFile.getAbsolutePath(), selectedAlgorithm);

            // Build a formatted message string
            String resultMessage = String.format(
                "File:  %s\n\nAlgorithm:  %s\n\nHash Result:\n%s",
                selectedFile.getName(),
                selectedAlgorithm,
                hashResult
            );

            // Show result window
            JOptionPane.showMessageDialog(null, resultMessage, "Hash Computation Complete", JOptionPane.INFORMATION_MESSAGE);

        } catch (NoSuchAlgorithmException e) {
            JOptionPane.showMessageDialog(null, "The algorithm is not supported.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error reading file: " +
e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Computes the hash of a file using a streaming buffer.
     */
    public static String calculateFileHash(String filePath, String algorithm)
            throws IOException, NoSuchAlgorithmException {
        return FileHashEvaluator.calculateFileHash(filePath, algorithm);
    }
}
