import javax.swing.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileInspector {

    public static void main(String[] args) {

        // Create file chooser
        JFileChooser chooser = new JFileChooser();

        // Set starting directory to src
        File workingDirectory = new File(
                System.getProperty("user.dir") + File.separator + "src"
        );

        chooser.setCurrentDirectory(workingDirectory);

        // Variables for counting
        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        // Open file chooser
        if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {

            File selectedFile = chooser.getSelectedFile();
            Path file = selectedFile.toPath();

            System.out.println("Reading file: " + selectedFile.getName());
            System.out.println("-----------------------------------");

            try (BufferedReader reader = Files.newBufferedReader(file)) {

                String line;

                // Read file one line at a time
                while ((line = reader.readLine()) != null) {

                    lineCount++;

                    // Display the line
                    System.out.println(line);

                    // Count characters
                    charCount += line.length();

                    // Count words
                    String trimmedLine = line.trim();

                    if (!trimmedLine.isEmpty()) {
                        String[] words = trimmedLine.split("\\s+");
                        wordCount += words.length;
                    }
                }

                // Display summary report
                System.out.println("\n========== FILE SUMMARY ==========");

                System.out.println("File Name: " + selectedFile.getName());

                System.out.println("Number of Lines: " + lineCount);

                System.out.println("Number of Words: " + wordCount);

                System.out.println("Number of Characters: " + charCount);

                System.out.println("==================================");

            } catch (IOException e) {

                System.out.println("Error reading file.");
                e.printStackTrace();
            }

        } else {

            System.out.println("No file selected. Exiting program.");
        }
    }
}