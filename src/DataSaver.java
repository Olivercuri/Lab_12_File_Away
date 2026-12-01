import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

import static java.nio.file.StandardOpenOption.CREATE;
import static java.nio.file.StandardOpenOption.TRUNCATE_EXISTING;

public class DataSaver {

    public static void main(String[] args) {

        Scanner console = new Scanner(System.in);

        // ArrayList to store CSV records
        ArrayList<String> records = new ArrayList<>();

        // ID counter
        int idNumber = 1;

        boolean addAnother = true;

        System.out.println("========== DATA SAVER ==========");

        // Continue collecting records
        while (addAnother) {

            System.out.println("\nEnter Person Information");

            // First name
            String firstName = SafeInput.getNonZeroLenString(
                    console,
                    "Enter first name: "
            );

            // Last name
            String lastName = SafeInput.getNonZeroLenString(
                    console,
                    "Enter last name: "
            );

            // Generate six-digit ID
            String id = String.format("%06d", idNumber);

            // Email
            String email = SafeInput.getNonZeroLenString(
                    console,
                    "Enter email: "
            );

            // Year of birth
            int birthYear = SafeInput.getRangedInt(
                    console,
                    "Enter year of birth: ",
                    1000,
                    9999
            );

            // Create CSV record
            String record = firstName + ", "
                    + lastName + ", "
                    + id + ", "
                    + email + ", "
                    + birthYear;

            // Store record
            records.add(record);

            System.out.println("\nRecord added successfully!");
            System.out.println("ID Number: " + id);

            idNumber++;

            // Ask whether to add another record
            addAnother = SafeInput.getYNConfirm(
                    console,
                    "Would you like to enter another record?"
            );
        }

        // Ask for output filename
        System.out.print("\nEnter the CSV filename: ");

        String fileName = console.nextLine().trim();

        // Add extension if necessary
        if (!fileName.toLowerCase().endsWith(".csv")) {
            fileName += ".csv";
        }

        // Create file in src directory
        File workingDirectory = new File(System.getProperty("user.dir"));

        Path file = Paths.get(
                workingDirectory.getPath(),
                "src",
                fileName
        );

        // Write records to CSV file
        try (BufferedWriter writer = Files.newBufferedWriter(
                file,
                CREATE,
                TRUNCATE_EXISTING)) {

            for (String record : records) {

                writer.write(record);

                writer.newLine();
            }

            System.out.println("\nCSV file successfully created!");

            System.out.println("File Location: " + file.toAbsolutePath());

            System.out.println("Total Records Saved: " + records.size());

        } catch (IOException e) {

            System.out.println("Error writing CSV file.");

            e.printStackTrace();
        }
    }
}