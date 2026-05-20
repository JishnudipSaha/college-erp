package admin;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import database.DatabaseConnection;

public class Admin {

    public static void adminMenu() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Admin Panel ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. View All Faculty");
            System.out.println("6. Add Faculty");
            System.out.println("7. Delete Faculty");
            System.out.println("8. Back to Main Menu");
            System.out.print("Choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1: addStudent(); break;
                case 2: viewAllStudents(); break;
                case 3: updateStudent(); break;
                case 4: deleteStudent(); break;
                case 5: viewAllFaculty(); break;
                case 6: addFaculty(); break;
                case 7: deleteFaculty(); break;
                case 8: return;
                default: System.out.println("Invalid choice");
            }
        }
    }

    private static void addStudent() {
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

    private static void updateStudent() {
        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DatabaseConnection.connect();

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New Name: ");
            String name = sc.nextLine();

            System.out.print("Enter New Department: ");
            String dept = sc.nextLine();

            String query = "UPDATE students SET name = ?, department = ? WHERE id = ?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, name);
            pst.setString(2, dept);
            pst.setInt(3, id);

            int rows = pst.executeUpdate();
            if (rows > 0) {
                System.out.println("Student Updated Successfully!");
            } else {
                System.out.println("Student not found.");
            }

            con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void deleteStudent() {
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

    private static void addFaculty() {
        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DatabaseConnection.connect();

            System.out.print("Enter Faculty Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Department: ");
            String dept = sc.nextLine();

            System.out.print("Enter Designation: ");
            String designation = sc.nextLine();

            String query = "INSERT INTO faculty(name, department, designation) VALUES(?,?,?)";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, name);
            pst.setString(2, dept);
            pst.setString(3, designation);
            pst.executeUpdate();

            System.out.println("Faculty Added Successfully!");
            con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewAllFaculty() {
        try {
            Connection con = DatabaseConnection.connect();

            String query = "SELECT * FROM faculty";
            PreparedStatement pst = con.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            System.out.println("\nID | Name | Department | Designation");
            System.out.println("---------------------------------------");

            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("department") + " | " +
                    rs.getString("designation")
                );
            }

            if (!found) {
                System.out.println("No faculty found.");
            }

            con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void deleteFaculty() {
        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DatabaseConnection.connect();

            System.out.print("Enter Faculty ID: ");
            int id = sc.nextInt();

            String query = "DELETE FROM faculty WHERE id = ?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, id);

            int rows = pst.executeUpdate();
            if (rows > 0) {
                System.out.println("Faculty Deleted Successfully!");
            } else {
                System.out.println("Faculty not found.");
            }

            con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
