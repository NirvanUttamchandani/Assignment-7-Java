public class MainCSVDriver {

    public static void main(String[] args) {

        StudentFileHandler.createCSV();

        StudentFileHandler.insertMoreRecords();

        StudentUpdater.updateMarksAndPercentage();

        StudentDeleteOperation.deleteStudent("102");

        DisplayCSVContent.showFileData();

        System.out.println("\nAll CRUD operations executed successfully.");
    }
}