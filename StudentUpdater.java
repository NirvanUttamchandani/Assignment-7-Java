import java.io.*;
import java.util.*;

public class StudentUpdater {

    static String FILE_PATH = "StudentDataSheet.csv";

    // Update marks4, marks5 and calculate percentage
    public static void updateMarksAndPercentage() {

        List<String[]> records = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {

            String line;
            boolean firstRow = true;

            while ((line = reader.readLine()) != null) {

                if (firstRow) {
                    records.add(line.split(","));
                    firstRow = false;
                    continue;
                }

                String[] row = line.split(",");

                row[6] = "82";
                row[7] = "78";

                double sum = 0;

                for (int i = 3; i <= 7; i++) {

                    sum += Integer.parseInt(row[i]);
                }

                double percentage = sum / 5.0;

                row[8] = String.valueOf(percentage);

                records.add(row);
            }

        } catch (IOException e) {

            System.out.println("Reading error: " + e.getMessage());
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_PATH))) {

            for (String[] r : records) {

                writer.println(String.join(",", r));
            }

            System.out.println("Marks updated successfully.");

        } catch (IOException e) {

            System.out.println("Writing error: " + e.getMessage());
        }
    }
}