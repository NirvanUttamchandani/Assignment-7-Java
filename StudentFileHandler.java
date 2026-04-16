import java.io.*;

public class StudentFileHandler {

    static String FILE_PATH = "StudentDataSheet.csv";

    // Create CSV file with header and initial rows
    public static void createCSV() {

        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_PATH))) {

            writer.println("studentId,name,branch,marks1,marks2,marks3,marks4,marks5,percentage");

            writer.println("101,Rohan,AIML,76,81,69,0,0,0");
            writer.println("102,Neha,CS,88,79,84,0,0,0");

            System.out.println("CSV file created successfully.");

        } catch (IOException e) {

            System.out.println("Error while creating file: " + e.getMessage());
        }
    }

    // Add additional rows
    public static void insertMoreRecords() {

        try (FileWriter writer = new FileWriter(FILE_PATH, true)) {

            writer.write("103,Aman,IT,65,72,70,0,0,0\n");
            writer.write("104,Pooja,ENTC,90,91,89,0,0,0\n");
            writer.write("105,Kunal,MECH,60,67,73,0,0,0\n");

            System.out.println("Additional rows inserted.");

        } catch (IOException e) {

            System.out.println("Insert operation failed: " + e.getMessage());
        }
    }
}