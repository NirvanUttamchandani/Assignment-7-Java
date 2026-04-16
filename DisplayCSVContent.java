import java.io.*;

public class DisplayCSVContent {

    static String FILE_PATH = "StudentDataSheet.csv";

    public static void showFileData() {

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {

            String line;

            System.out.println("\nUpdated CSV Content:\n");

            while ((line = reader.readLine()) != null) {

                System.out.println(line);
            }

        } catch (IOException e) {

            System.out.println("Display error: " + e.getMessage());
        }
    }
}