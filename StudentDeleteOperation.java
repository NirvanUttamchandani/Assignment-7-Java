import java.io.*;
import java.util.*;

public class StudentDeleteOperation {

    static String FILE_PATH = "StudentDataSheet.csv";

    // Delete record using studentId
    public static void deleteStudent(String id) {

        List<String> updatedList = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {

            String line;

            while ((line = reader.readLine()) != null) {

                if (!line.startsWith(id + ",")) {

                    updatedList.add(line);
                }
            }

        } catch (IOException e) {

            System.out.println("Deletion read error: " + e.getMessage());
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_PATH))) {

            for (String record : updatedList) {

                writer.println(record);
            }

            System.out.println("Student record deleted.");

        } catch (IOException e) {

            System.out.println("Deletion write error: " + e.getMessage());
        }
    }
}