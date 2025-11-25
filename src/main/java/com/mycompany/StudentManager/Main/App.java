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
                case 1 -> {
                    System.out.println("\n--- Add Student ---\n");
                    manager.addStudent(sc);
                }
                case 2 -> {
                    System.out.println("\n--- Show List Students ---\n");
                    manager.viewStudent();
                }
                case 3 -> {
                    System.out.println("\n--- Find Student ---\n");
                    manager.findStudentBySvID(sc);
                }
                case 4 -> {
                    System.out.println("\n--- Update Student Information ---\n");
                    manager.updateStudentBySvID(sc);
                }
                case 5 -> {
                    System.out.println("\n--- Delete Student ---\n");
                    manager.deleteStudentBySvID(sc);
                }
                case 0 -> {
                    System.out.println("\n--- Exit ---\n");
                    return;
                }
                default ->
                    System.out.println("--- Error ---");
            }
        } while (choice != 0);
    }
}
