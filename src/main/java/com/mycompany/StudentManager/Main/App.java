package com.mycompany.StudentManager.Main;

import com.mycompany.StudentManager.Service.StudentService;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        StudentService manager = new StudentService("src/main/java/FileData/student.txt");
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--Menu--");
            System.out.println("\n1. Add Student");
            System.out.println("\n2. Show List Students");
            System.out.println("\n3. Find Students By Student Code");
            System.out.println("\n4. Update Student Information");
            System.out.println("\n5. Delete Student");
            System.out.println("\n0. Exit");
            System.out.printf("\n==> Select Program: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("\n--- Add Student ---\n");
                    manager.addStudent(sc);
                    break;
                case 2:
                    System.out.println("\n--- Show List Students ---\n");
                    manager.viewStudent();
                    break;
                case 3:
                    System.out.println("\n--- Find Student ---\n");
                    manager.findStudentBySvID(sc);
                    break;
                case 4:
                    System.out.println("\n--- Update Student Information ---\n");
                    manager.updateStudentBySvID(sc);
                    break;
                case 5:
                    System.out.println("\n--- Delete Student ---\n");
                    manager.deleteStudentBySvID(sc);
                    break;
                case 0:
                    System.out.println("\n--- Exit ---\n");
                    return;
                default:
                    System.out.println("--- Error ---");
                    break;
            }
        } while (choice != 0);
    }
}
