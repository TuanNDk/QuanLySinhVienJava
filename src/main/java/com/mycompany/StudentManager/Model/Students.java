package com.mycompany.StudentManager.Model;

import java.io.Serializable;

public class Students implements Serializable {

    private int id;
    private String svID, svName, address;
    private int DOB;
    private double averageScore;

    public Students() {
    }

    public Students(int id, String svID, String svName, int DOB, String address, double averageScore) {
        this.id = id;
        this.svID = svID;
        this.svName = svName;
        this.DOB = DOB;
        this.address = address;
        this.averageScore = averageScore;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSvID() {
        return svID;
    }

    public void setSvID(String svID) {
        this.svID = svID;
    }

    public String getSvName() {
        return svName;
    }

    public void setSvName(String svName) {
        this.svName = svName;
    }

    public int getDOB() {
        return DOB;
    }

    public void setDOB(int DOB) {
        this.DOB = DOB;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getAverageScore() {
        return averageScore;
    }

    public void setAverageScore(double averageScore) {
        this.averageScore = averageScore;
    }

    @Override
    public String toString() {
        return id + ";"
                + svID + ";"
                + svName + ";"
                + DOB + ";"
                + address + ";"
                + averageScore;
    }

    // Chuyển dữ liệu từ file thành đối tượng Student
    public static Students fromFileString(String line) {
        String[] parts = line.split(";");
        if (parts.length != 6) {
            throw new IllegalArgumentException("Invalid data line:" + line);
        }

        int id = Integer.parseInt(parts[0].trim());
        String svID = parts[1].trim();
        String svName = parts[2].trim();
        int DOB = Integer.parseInt(parts[3].trim());
        String address = parts[4].trim();
        double averageScore = Double.parseDouble(parts[5].trim());

        return new Students(id, svID, svName, DOB, address, averageScore);
    }
}
