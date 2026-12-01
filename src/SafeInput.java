import java.util.Scanner;

public class SafeInput {

    // Get a non-empty String
    public static String getNonZeroLenString(
            Scanner console,
            String prompt) {

        String input;

        do {

            System.out.print(prompt);

            input = console.nextLine().trim();

            if (input.isEmpty()) {

                System.out.println("Input cannot be empty.");
            }

        } while (input.isEmpty());

        return input;
    }

    // Get an integer within a specified range
    public static int getRangedInt(
            Scanner console,
            String prompt,
            int low,
            int high) {

        while (true) {

            System.out.print(prompt);

            if (console.hasNextInt()) {

                int value = console.nextInt();

                console.nextLine();

                if (value >= low && value <= high) {

                    return value;

                } else {

                    System.out.println(
                            "Enter a number between " + low + " and " + high
                    );
                }

            } else {

                String trash = console.nextLine();

                System.out.println("Invalid input: " + trash);
            }
        }
    }

    // Get Yes or No confirmation
    public static boolean getYNConfirm(
            Scanner console,
            String prompt) {

        while (true) {

            System.out.print(prompt + " (Y/N): ");

            String input = console.nextLine().trim();

            if (input.equalsIgnoreCase("Y")) {

                return true;

            } else if (input.equalsIgnoreCase("N")) {

                return false;

            } else {

                System.out.println("Please enter Y or N.");
            }
        }
    }
}