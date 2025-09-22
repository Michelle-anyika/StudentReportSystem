//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.io.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String fileName = "students.txt";  // file to save data
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== Student Report System =====");
            System.out.println("1. Add Student Details");
            System.out.println("2. View Student Report");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        StudentReportSystem.writeStudentDetails(fileName, scanner);
                        break;
                    case 2:
                        StudentReportSystem.readStudentDetails(fileName);
                        break;
                    case 3:
                        System.out.println("Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice! Please enter 1, 2, or 3.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number");
                choice = 0; // keep loop running
            }

        } while (choice != 3);

        scanner.close(); // close scanner at the end
    }
}
