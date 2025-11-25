package com.mycompany.StudentManager.Service;

import com.mycompany.StudentManager.Model.Students;
import com.mycompany.StudentManager.Util.ValidationUtils;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.StringJoiner;
import java.util.stream.Stream;

public class StudentService {

    private final String filePath;

    // Check create File
    public StudentService(String filePath) {
        this.filePath = filePath;
        File file = new File(filePath);
        if (!file.exists()) {
            try {
                file.getParentFile().mkdirs(); // mkdirs() Dùng khi tạo file có thư mục cha
                boolean created = file.createNewFile();
                if (created) {
                    System.out.println("\n==> File created successfully <==");
                } else {
                    System.out.println("\n==> File creation failed <==");
                }
            } catch (IOException e) {
                System.out.println("\n==> Error: " + e.getMessage());
            }
        } else {
            System.out.println("\n==> File already exists <==");
        }
    }

    // Check Duplicates ID & svID
    public boolean isDuplicateStudent(String fullName, int dob, String address, String exceptID) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }
                Students std = Students.fromFileString(line);
                if (std == null) {
                    continue;
                }
                if (std.getSvID().trim().equalsIgnoreCase(exceptID)) {
                    continue;
                }
                if (std.getSvName().trim().equalsIgnoreCase(fullName)
                        && std.getDOB() == dob
                        && std.getAddress().trim().equalsIgnoreCase(address)) {
                    return true;
                }
            }
        } catch (Exception e) {
            System.out.println("--- Error: " + e.getMessage());
        }
        return false;
    }

    // Check data for every single line from file
    private Students parseStudents(String line, int lineNumber) {
        String[] parts = line.split(";");

        if (parts.length != 6) {
            System.out.printf("Line: %d,\n Invalid data line: %s.", lineNumber, line);
            return null;
        }

        String idStr = parts[0].trim();
        String studentId = parts[1].trim();
        String fullName = parts[2].trim();
        String dobStr = parts[3].trim();
        String address = parts[4].trim();
        String avgScoreStr = parts[5].trim();

        // check empty
        if (Stream.of(idStr, studentId, fullName, dobStr, address, avgScoreStr).anyMatch(String::isEmpty)) {
            System.out.printf("Line: %d,\n Invalid data line: %s.", lineNumber, line);
            return null;
        }

        try {
            int id = Integer.parseInt(idStr);
            int dob = Integer.parseInt(dobStr);
            double avgScore = Double.parseDouble(avgScoreStr);
            return new Students(id, studentId, fullName, dob, address, avgScore);
        } catch (NumberFormatException e) {
            System.out.printf("Line: %d,\n Invalid data line: %s.", lineNumber, line);
            return null;
        }
    }

    // Get ID
    private int getMaxId() {
        int maxId = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            String lastLine = null;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    lastLine = line;
                }
                if (lastLine != null) {
                    String[] part = lastLine.split(";");
                    try {
                        int id = Integer.parseInt(part[0].trim());
                        if (id > maxId) {
                            maxId = id;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("\n -- Error: " + e.getMessage());
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("\n => Error reading ID: " + e.getMessage());
        }
        return maxId;
    }

    // Check Input Name
    public String inputName(String name, Scanner sc) {
        do {
            System.out.println("\n -- Enter Student Name: ");
            name = sc.nextLine().trim();
            if (!ValidationUtils.isValidName(name)) {
                System.out.println("\n ==> Invalid Name <== \n");
            }
        } while (!ValidationUtils.isValidName(name));
        return name;
    }

    // Check input update name
    public String inputUpdateName(String name, Scanner sc) {
        while (true) {
            System.out.println("\n -- Enter Student Name (press Enter to keep: " + name + "): ");
            String input = sc.nextLine().trim();
            if (input.isEmpty()) {
                return name;
            }
            if (input.matches("[a-zA-ZÀ-Ỹà-ỹ\\s]+")) {
                return input;
            } else {
                System.out.println("==> Invalid Name.");
            }
        }
    }

    // Check DOB
    public int inputDOB(int dob, Scanner sc) {
        int currentYear = Year.now().getValue();
        while (true) {
            System.out.println("\n -- Enter Student DOB: ");
            String input = sc.nextLine().trim();

            if (!input.matches("^-?\\d+$")) {
                System.out.println("==> DOB must be numbers.\n");
                continue;
            }

            dob = Integer.parseInt(input);
            if (ValidationUtils.isValidDOB(dob)) {
                return dob;
            }
            System.out.println("\n ==> The DOB must be between 1900 and " + currentYear + ".\n");
        }
    }

    // Check input update DOB
    public int inputUpdateDOB(int dob, Scanner sc) {
        int currentYear = Year.now().getValue();
        while (true) {
            System.out.println("\n -- Enter Student DOB (press Enter to keep: " + dob + "): ");
            String input = sc.nextLine().trim();
            if (input.isEmpty()) {
                return dob;
            }

            if (!input.matches("^-?\\d+$")) {
                System.out.println("==> DOB must be numbers.\n");
                continue;
            }

            int newDOB = Integer.parseInt(input);
            if (ValidationUtils.isValidDOB(newDOB)) {
                return newDOB;
            }
            System.out.println("\n ==> The DOB must be between 1900 and " + currentYear + ".\n");
        }
    }

    // Check Address
    public String inputAddress(String add, Scanner sc) {
        do {
            System.out.println("\n -- Enter Student Address: ");
            add = sc.nextLine().trim();
            if (!ValidationUtils.isValidAdd(add)) {
                System.out.println("\n ==> Address cannot be empty <== \n");
            }
        } while (!ValidationUtils.isValidAdd(add));
        return add;
    }

    // Check input update Address
    public String inputUpdateAddress(String add, Scanner sc) {
        while (true) {
            System.out.println("\n -- Enter Student Address (press Enter to keep: " + add + "): ");
            String input = sc.nextLine().trim();
            if (input.isEmpty()) {
                return add;
            }
            return input;
        }
    }

    // Check AVG Score
    public double inputAvgScore(double avgScore, Scanner sc) {
        while (true) {
            System.out.println("\n -- Enter Student AVG Score: ");
            String input = sc.nextLine().trim();
            if (!input.matches("^\\d+(\\.\\d+)?$")) {
                System.out.println("\n ==> Invalid AVG Score <== \n");
                continue;
            }

            avgScore = Double.parseDouble(input);
            if (ValidationUtils.isValidAvgScore(avgScore)) {
                return avgScore;
            }
            System.out.println("==> AVG Score must be between 0 and 100.\n");
        }
    }

    // Check input update AVG Score
    public double inputUpdateAvgScore(double score, Scanner sc) {
        while (true) {
            System.out.println("\n -- Enter Student AVG Score (press Enter to keep: " + score + "): ");
            String input = sc.nextLine().trim();
            if (input.isEmpty()) {
                return score;
            }
            if (!input.matches("^[0-9]+(\\.[0-9]+)?$")) {
                System.out.println("\n ==> Invalid AVG Score <== \n");
                continue;
            }

            double newAvgScore = Double.parseDouble(input);
            if (ValidationUtils.isValidAvgScore(newAvgScore)) {
                return newAvgScore;
            }
            System.out.println("==> AVG Score must be between 0 and 100.\n");
        }
    }

    // View
    public void viewStudent() {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean isEmpty = true;
            int lineNumber = 0;

            while ((line = br.readLine()) != null) {
                lineNumber++;

                if (line.trim().isEmpty()) {
                    continue;
                }
                isEmpty = false;

                Students std = parseStudents(line, lineNumber);
                if (std == null) {
                    continue;
                }

                StringJoiner errorMessages = new StringJoiner("\n ");
                
                if (!ValidationUtils.isValidName(std.getSvName())) {
                    errorMessages.add("==> Invalid Student Name: " + std.getSvName());
                }
                
                if (!ValidationUtils.isValidAdd(std.getAddress())) {
                    errorMessages.add("==> Invalid Student Address: " + std.getAddress());
                }

                if (!ValidationUtils.isValidDOB(std.getDOB())) {
                    errorMessages.add("==> Invalid Student DOB: " + std.getDOB());
                }

                if (!ValidationUtils.isValidAvgScore(std.getAverageScore())) {
                    errorMessages.add("==> Invalid Student AVG Score: " + std.getAverageScore());
                }

                if (errorMessages.length() == 0) {
                    System.out.println(std + "\n");
                } else {
                    System.out.println(std);
                    System.out.println("Invalid Student Information:\n " + errorMessages + "\n");
                }
            }
            if (isEmpty) {
                System.out.println("==> Empty File.");
            }
        } catch (Exception e) {
            System.out.println("\n Error reading file." + e.getMessage());
        }
    }

    // Add Student
    public void addStudent(Scanner sc) {
        while (true) {
            try {
                int Id = getMaxId() + 1;
                String studentId = "SV" + Id;
                String fullName = null;
                fullName = inputName(fullName, sc);
                int dob = 0;
                dob = inputDOB(dob, sc);
                String address = null;
                address = inputAddress(address, sc);
                double averageScore = 0;
                averageScore = inputAvgScore(averageScore, sc);

                if (isDuplicateStudent(fullName, dob, address, studentId)) {
                    System.out.println("==> Add Student Failed! Student already exists.");
                } else {
                    Students std = new Students(Id, studentId, fullName, dob, address, averageScore);
                    try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath, true))) {
                        bw.write(std.toString());
                        bw.newLine();
                        System.out.println("--- Add Student Successfully ---");
                    }
                }
                break;
            } catch (IOException e) {
                System.out.println("--- Add Student Failed: " + e.getMessage());
            }
        }
    }

    // Search Student By Student ID
    public void findStudentBySvID(Scanner sc) {
        String studentId;
        do {
            System.out.println("--- Enter Student ID: ");
            studentId = sc.nextLine().trim();

            if (!ValidationUtils.isValidSvId(studentId)) {
                System.out.println("==> Invalid Student ID.");
            }
        } while (!ValidationUtils.isValidSvId(studentId));

        // Read file & search
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            List<Students> listStudents = new ArrayList<>();

            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                Students std = parseStudents(line, 0);
                if (std == null) {
                    continue;
                }

                if (std.getSvID().equalsIgnoreCase(studentId)) {
                    System.out.println("\n--- Student with Student ID: " + studentId + " ---");
                    listStudents.add(std);
                }
            }

            //Output Result
            if (listStudents.isEmpty()) {
                System.out.println("==> Student Not Found.");
            } else if (listStudents.size() > 1) {
                System.out.println("==> Error! Duplicate Student ID.");
            } else {
                System.out.println(listStudents.get(0));
            }
        } catch (Exception e) {
            System.out.println("==> Error Finding Student: " + e.getMessage());
        }
    }

    // Update Student By Student ID
    public void updateStudentBySvID(Scanner sc) {
        String studentId;
        do {
            System.out.println("--- Enter Student ID: ");
            studentId = sc.nextLine().trim();

            if (!ValidationUtils.isValidSvId(studentId)) {
                System.out.println("==> Invalid Student ID.");
            }
        } while (!ValidationUtils.isValidSvId(studentId));

        File inputFile = new File(filePath);
        File tempFile = new File("src/main/java/FileData/temp.txt");

        List<String> lines = new ArrayList<>();
        List<Students> checkStudent = new ArrayList<>();

        // Read file data
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                lines.add(line);
                Students std = parseStudents(line, 0);
                if (std == null) {
                    continue;
                }
                if (std.getSvID().trim().equalsIgnoreCase(studentId)) {
                    checkStudent.add(std);
                }
            }
        } catch (Exception e) {
            System.out.println("==> Error Reading File: " + e.getMessage());
        }

        // Validate student existence
        if (checkStudent.isEmpty()) {
            System.out.println("==> Student Not Found!");
            return;
        }

        if (checkStudent.size() > 1) {
            System.out.println("==> Error! Duplicate Student ID: " + studentId);
            return;
        }

        // Get Student to update
        Students updatedStudent = checkStudent.get(0);
        System.out.println("--- Current Information: " + updatedStudent);

        // Input new information
        String newName = inputUpdateName(updatedStudent.getSvName(), sc);
        int newDOB = inputUpdateDOB(updatedStudent.getDOB(), sc);
        String newAdd = inputUpdateAddress(updatedStudent.getAddress(), sc);
        double newAvgScore = inputUpdateAvgScore(updatedStudent.getAverageScore(), sc);

        // Check duplicate (ignore same ID)
        if (isDuplicateStudent(newName, newDOB, newAdd, updatedStudent.getSvID())) {
            System.out.println("==> Duplicate student! Update failed.");
            return;
        }

        // Apply updates
        updatedStudent.setSvName(newName);
        updatedStudent.setDOB(newDOB);
        updatedStudent.setAddress(newAdd);
        updatedStudent.setAverageScore(newAvgScore);

        // Write file
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(tempFile))) {
            for (String line : lines) {
                Students std = Students.fromFileString(line);
                if (std != null && std.getSvID().trim().equalsIgnoreCase(studentId)) {
                    bw.write(updatedStudent.toString());
                } else {
                    bw.write(line);
                }
                bw.newLine();
            }
        } catch (Exception e) {
            System.out.println("==> Write File Failed! " + e.getMessage());
        }

        // Replace original file
        try {
            Files.deleteIfExists(inputFile.toPath());
            Files.move(tempFile.toPath(), inputFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
            System.out.println("==> Updated Successfully!");
        } catch (IOException e) {
            System.out.println("==> Error Replace File: " + e.getMessage());
        }
    }

    // Delete Student By Student ID
    public void deleteStudentBySvID(Scanner sc) {
        String studentId;
        do {
            System.out.println("--- Enter Student ID: ");
            studentId = sc.nextLine().trim();

            if (!ValidationUtils.isValidSvId(studentId)) {
                System.out.println("==> Invalid Student ID.");
            }
        } while (!ValidationUtils.isValidSvId(studentId));

        File inputFile = new File(filePath);
        File tempFile = new File("src/main/java/FileData/temp.txt");

        boolean deleted = false;
        int lineNumber = 0;
        boolean found = false;

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile)); BufferedWriter bw = new BufferedWriter(new FileWriter(tempFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                Students std = parseStudents(line, lineNumber);
                lineNumber++;

                if (std == null) {
                    bw.write(line);
                    bw.newLine();
                    continue;
                }
                if (std.getSvID().equalsIgnoreCase(studentId)) {
                    found = true;
                    System.out.println("--- Found Student: " + studentId + "\n" + std);
                    System.out.println("Confirm to Delete (Y/N)");
                    String confirm = sc.nextLine().trim();

                    if (confirm.equalsIgnoreCase("Y")) {
                        deleted = true;
                        continue;
                    }
                }

                bw.write(line);
                bw.newLine();
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        if (!found) {
            tempFile.delete();
            System.out.println("==> Student Not Found <==");
        }

        if (deleted) {
            try {
                Files.deleteIfExists(inputFile.toPath());
                Files.move(tempFile.toPath(), inputFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
                System.out.println("==> Delete Successfully <==");
            } catch (IOException e) {
                System.out.println("==> Error replate file: " + e.getMessage());
            }
        } else {
            tempFile.delete();
            System.out.println("-- Delete Canceled --");
        }

    }
}
