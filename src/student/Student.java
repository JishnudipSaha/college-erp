package student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import database.DatabaseConnection;

public class Student {

    public static void studentMenu() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Student Panel ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. View Student by ID");
            System.out.println("4. Update Marks");
            System.out.println("5. Delete Student");
            System.out.println("6. Back to Main Menu");
            System.out.print("Choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1: addStudent(); break;
                case 2: viewAllStudents(); break;
                case 3: viewStudentById(); break;
                case 4: updateMarks(); break;
                case 5: deleteStudent(); break;
                case 6: return;
                default: System.out.println("Invalid choice");
            }
        }
    }

    public static void addStudent() {
        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DatabaseConnection.connect();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Department: ");
            String dept = sc.nextLine();

            String query = "INSERT INTO students(name, department, attendance, marks) VALUES(?,?,0,0)";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, name);
            pst.setString(2, dept);
            pst.executeUpdate();

            System.out.println("Student Added Successfully!");

            con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void viewAllStudents() {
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

    public static void viewStudentById() {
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

    public static void updateMarks() {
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

    public static void deleteStudent() {
        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DatabaseConnection.connect();

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();

            String query = "DELETE FROM students WHERE id = ?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, id);

            int rows = pst.executeUpdate();
            if (rows > 0) {
                System.out.println("Student Deleted Successfully!");
            } else {
                System.out.println("Student not found.");
            }

            con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
