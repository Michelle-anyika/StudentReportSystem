import java.io.*;
import java.util.Scanner;

public class StudentReportSystem {

    // Method to write student details into file
    public static void writeStudentDetails(String fileName, Scanner scanner) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
            System.out.print("Enter Student Name: ");
            String name = scanner.nextLine();

            System.out.print("Enter Roll Number: ");
            int rollNo = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter Marks: ");
            double marks = Double.parseDouble(scanner.nextLine());

            writer.write("Name: " + name + ", Roll No: " + rollNo + ", Marks: " + marks);
            writer.newLine();

            System.out.println("Student info saved successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Please enter correct Roll Number or Marks.");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    // Method to read student details from file
    public static void readStudentDetails(String fileName) {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            System.out.println("\n--- Student Report ---");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            System.out.println("-----------------------");
        } catch (FileNotFoundException e) {
            System.out.println("File not found! Please add some student details first.");
        } catch (IOException e) {
            System.out.println("Error reading from file: " + e.getMessage());
        }
    }
}
