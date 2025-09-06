import java.util.*;
import java.io.*;

public class StudentGradeTracker {

    // Calculate average
    public static double calculateAverage(ArrayList<Integer> grades) {
        int sum = 0;
        for (int g : grades) {
            sum += g;
        }
        return (double) sum / grades.size();
    }

    // Generate remark
    public static String getRemark(int grade) {
        if (grade >= 90) return "Excellent";
        else if (grade >= 75) return "Good";
        else if (grade >= 50) return "Average";
        else return "Fail";
    }

    // Save report to file
    public static void saveReport(ArrayList<String> names, ArrayList<Integer> grades) {
        try {
            FileWriter writer = new FileWriter("GradeReport.txt");
            writer.write("--- Student Grade Report ---\n");
            writer.write(String.format("%-12s %-8s %-10s\n", "Name", "Grade", "Remark"));
            writer.write("----------------------------------\n");

            for (int i = 0; i < names.size(); i++) {
                writer.write(String.format("%-12s %-8d %-10s\n", names.get(i), grades.get(i), getRemark(grades.get(i))));
            }

            writer.write("\nClass Statistics:\n");
            writer.write("-----------------\n");
            writer.write("Total Students : " + names.size() + "\n");
            writer.write("Average Score  : " + String.format("%.2f", calculateAverage(grades)) + "\n");
            writer.write("Highest Score  : " + Collections.max(grades) + "\n");
            writer.write("Lowest Score   : " + Collections.min(grades) + "\n");

            writer.close();
            System.out.println("\n Report saved to GradeReport.txt");
        } catch (IOException e) {
            System.out.println(" Error saving report: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<String> names = new ArrayList<>();
        ArrayList<Integer> grades = new ArrayList<>();

        System.out.println("--- Student Grade Tracker ---");
        System.out.println("1. Enter Students & View Report");
        System.out.println("2. Save Report to File");
        System.out.println("3. Exit");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine(); // consume newline

        if (choice == 1) {
            System.out.print("Enter number of students: ");
            int n = sc.nextInt();
            sc.nextLine();

            for (int i = 0; i < n; i++) {
                System.out.print("Enter student name: ");
                String name = sc.nextLine();

                System.out.print("Enter grade: ");
                int grade = sc.nextInt();
                sc.nextLine();

                names.add(name);
                grades.add(grade);
            }

            // Print Summary Report
            System.out.println("\n--- Student Grade Report ---");
            System.out.printf("%-12s %-8s %-10s\n", "Name", "Grade", "Remark");
            System.out.println("----------------------------------");

            for (int i = 0; i < names.size(); i++) {
                System.out.printf("%-12s %-8d %-10s\n", names.get(i), grades.get(i), getRemark(grades.get(i)));
            }

            System.out.println("\nClass Statistics:");
            System.out.println("-----------------");
            System.out.printf("Total Students : %d\n", names.size());
            System.out.printf("Average Score  : %.2f\n", calculateAverage(grades));
            System.out.println("Highest Score  : " + Collections.max(grades));
            System.out.println("Lowest Score   : " + Collections.min(grades));

            // Ask if user wants to save
            System.out.print("\nDo you want to save this report to file? (yes/no): ");
            String save = sc.nextLine();
            if (save.equalsIgnoreCase("yes")) {
                saveReport(names, grades);
            }

        } else if (choice == 2) {
            if (names.isEmpty()) {
                System.out.println(" No data to save. Enter students first.");
            } else {
                saveReport(names, grades);
            }
        } else {
            System.out.println("Exiting program. Goodbye!");
        }
    }
}
