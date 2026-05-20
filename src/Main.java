import java.util.Scanner;

import student.Student;
import admin.Admin;
import faculty.Faculty;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n================================");
            System.out.println("    COLLEGE ERP SYSTEM");
            System.out.println("================================");
            System.out.println("1. Student Panel");
            System.out.println("2. Admin Panel");
            System.out.println("3. Faculty Panel");
            System.out.println("4. Exit");
            System.out.println("================================");
            System.out.print("Choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    Student.studentMenu();
                    break;

                case 2:
                    Admin.adminMenu();
                    break;

                case 3:
                    Faculty.facultyMenu();
                    break;

                case 4:
                    System.out.println("Thank you for using College ERP!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
