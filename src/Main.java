import java.io.BufferedReader;
import java.io.FileReader;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        // Store session logs in memory during runtime using ArrayList
        ArrayList<String> sessions = new ArrayList<>();

        System.out.println("Welcome to the Music Practice Tracker!");
        System.out.println("Display Main Menu:");

        // Keep the loop running until user chooses to exit (choice 4)
        while (choice != 4) {
            System.out.println("1. Log Practice");
            System.out.println("2. View Summary");
            System.out.println("3. View Summary by Instrument");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            // Read the entire line so that hitting enter
            // doesn't cause the program to hang
            String input = scanner.nextLine();
            
            // Try to convert the input to an integer safely
            // without crashing the program
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number (1, 2, 3 or 4).");
                continue;  // Skip the rest of the while loop and show the main menu again
            }   

            if (choice == 1) {
                System.out.print("Enter instrument: ");
                String instrument = scanner.nextLine();

                int minutes = -1;
                while (minutes < 0) {
                    System.out.print("Enter practice time (minutes): ");
                    // Read minutes as a string in case the user gives letters or just hits enter as input
                    String minutesInput = scanner.nextLine();

                    // Try to convert minutesInput into an integer safely without crashing the program
                    try {
                        minutes = Integer.parseInt(minutesInput);

                        // Check if the user put in a negative number (edge-case)
                        if (minutes < 0) {
                            System.out.println("Please enter a positive number for minutes spent practicing.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid number.");
                    }
                }

                // Format it this way so that we can use split(",")
                // to break the instrument and practice (in minutes) 
                // data to calculate the summary statistics
                String sessionEntry = instrument + "," + minutes;
                sessions.add(sessionEntry);

                // Use PrintWriter and FileWriter to save the session entry to sessions.csv
                // Passing 'true' to FileWriter ensures new entries append instead of overwriting
                // what's already on sessions.csv
                try (PrintWriter pw = new PrintWriter(new FileWriter("sessions.csv", true))) {
                    pw.println(sessionEntry);
                    System.out.println("Session saved successfully to the file!");
                } catch (IOException e) {
                    System.out.println("An error occurred while saving the session to the file.");
                }

            } else if (choice == 2) {
                int totalSessions = 0;
                ArrayList<Integer> minutes = new ArrayList<>();

                // Read previous practice sessions from sessions.csv using BufferedReader
                try (BufferedReader br = new BufferedReader(new FileReader("sessions.csv"))) {
                    String line = "";

                    // Loop through each line in the file until there are no more lines (null indicates no more lines)
                    while  ((line = br.readLine()) != null) {
                        // Split the entry into an array (arr[0] is the instrument and arr[1] is the time spent practicing)
                        String[] arr = line.split(",");

                        // Convert the time spent practicing (in minutes) from a string to an integer and add it to the list
                        minutes.add(Integer.parseInt(arr[1]));
                        totalSessions++;
                    }
                } catch (IOException e) {
                    // In case if sessions.csv hasn't been created yet . . . it handles that case!
                    System.out.println("Whoops! The file sessions.csv does not exist yet! First add some practice sessions so that we can calculate the statistics for you :)");
                }

                // Initialize the variable that holds the sum of all the practice sessions' minutes
                int totalMinutes = 0;

                // Loop through the ArrayList to add up every recorded practice session time length (in minutes)
                for (int i = 0; i < minutes.size(); i++) {
                    totalMinutes += minutes.get(i);
                }

                // Convert the total minutes spent practicing into hours
                double totalHours = totalMinutes / 60.0;

                // Display the final statistics, using String.format to keep the output clean (2 decimal places)
                System.out.println("Total hours spent practicing: " + String.format("%.2f", totalHours));
                System.out.println("Total Sessions: " + totalSessions);
            } else if (choice == 3) {
                System.out.print("Enter instrument to filter by: ");
                String instrument = scanner.nextLine();

                int totalSessions = 0;
                ArrayList<Integer> minutes = new ArrayList<>();

                // Read previous practice sessions from sessions.csv using BufferedReader
                try (BufferedReader br = new BufferedReader(new FileReader("sessions.csv"))) {
                    String line = "";

                    // Loop through each line in the file until there are no more lines (null indicates no more lines)
                    while ((line = br.readLine()) != null) {
                        // Split the entry into an array (arr[0] is the instrument and arr[1] is the time spent practicing)
                        String[] arr = line.split(",");

                        // Add the time only if it belongs to the instrument the user wants to filter
                        // Convert the time spent practicing (in minutes) from a string into an integer and add it to the list
                        if (arr[0].equalsIgnoreCase(instrument)) {
                            minutes.add(Integer.parseInt(arr[1]));
                            totalSessions++;
                        }
                    }
                } catch (IOException e) {
                    // In case if sessions.csv hasn't been created yet ... it handles that case!
                    System.out.println("Whoops! The file sessions.csv does not exist yet! First add some practice sessions so that we can calculate the statistics for you :)");
                }

                // Initialize the variable that holds the sum of all the practice sessions' minutes
                int totalMinutes = 0;

                // Loop through the ArrayList to add up every recorded practice session time length (in minutes) that is associated with that instrument
                for (int i = 0; i < minutes.size(); i++) {
                    totalMinutes += minutes.get(i);
                }

                // Convert the total minutes spent practicing into hours
                double totalHours = totalMinutes / 60.0;

                // Display the final statistics, using String.format to keep the output clean (2 decimal places)
                System.out.println("---Filtered Summary for " + instrument + "---");
                System.out.println("Total hours practicing " + instrument + ": " + String.format("%.2f", totalHours));
                System.out.println("Total Sessions: " + totalSessions);
            } else if (choice == 4) {
                System.out.println("Thank you for choosing the Music Practice Tracker!");
            } else {
                System.out.println("Invalid choice. Please enter 1, 2, 3, or 4.");

            }
        }
        scanner.close();
    }
}