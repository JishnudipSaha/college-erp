package faculty;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import database.DatabaseConnection;

public class Faculty {

    public static void facultyMenu() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Faculty Panel ---");
            System.out.println("1. View All Students");
            System.out.println("2. View Student by ID");
            System.out.println("3. Update Student Marks");
            System.out.println("4. Update Student Attendance");
            System.out.println("5. Back to Main Menu");
            System.out.print("Choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1: viewAllStudents(); break;
                case 2: viewStudentById(); break;
                case 3: updateMarks(); break;
                case 4: updateAttendance(); break;
                case 5: return;
                default: System.out.println("Invalid choice");
            }
        }
    }

    private static void viewAllStudents() {
        try {
            Connection con = DatabaseConnection.connect();

            String query = "SELECT * FROM students";
            PreparedStatement pst = con.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            System.out.println("\nID | Name | Department | Attendance | Marks");
            System.out.println("----------------------------------------------");

            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("department") + " | " +
                    rs.getInt("attendance") + " | " +
                    rs.getInt("marks")
                );
            }

            if (!found) {
                System.out.println("No students found.");
            }

            con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewStudentById() {
        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DatabaseConnection.connect();

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();

            String query = "SELECT * FROM students WHERE id = ?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                System.out.println("\nID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Department: " + rs.getString("department"));
                System.out.println("Attendance: " + rs.getInt("attendance"));
                System.out.println("Marks: " + rs.getInt("marks"));
            } else {
                System.out.println("Student not found.");
            }

            con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void updateMarks() {
        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DatabaseConnection.connect();

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();

            System.out.print("Enter New Marks: ");
            int marks = sc.nextInt();

            String query = "UPDATE students SET marks = ? WHERE id = ?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, marks);
            pst.setInt(2, id);

            int rows = pst.executeUpdate();
            if (rows > 0) {
                System.out.println("Marks Updated Successfully!");
            } else {
                System.out.println("Student not found.");
            }

            con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void updateAttendance() {
        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DatabaseConnection.connect();

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();

            System.out.print("Enter New Attendance: ");
            int attendance = sc.nextInt();

            String query = "UPDATE students SET attendance = ? WHERE id = ?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, attendance);
            pst.setInt(2, id);

            int rows = pst.executeUpdate();
            if (rows > 0) {
                System.out.println("Attendance Updated Successfully!");
            } else {
                System.out.println("Student not found.");
            }

            con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
