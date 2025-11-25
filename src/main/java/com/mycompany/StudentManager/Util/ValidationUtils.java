package com.mycompany.StudentManager.Util;

import java.time.Year;

public class ValidationUtils {

//    // Check Student ID
    public static boolean isValidSvId(String svId) {
        if (svId == null || svId.trim().isEmpty()) {
            return false;
        }
        return svId.matches("(?i)^SV\\d+$");        
    }

    // Check Name
    public static boolean isValidName(String fullName) {
        if (fullName.trim().isEmpty()) {
            return false;
        } else {
            return fullName != null && fullName.matches("[a-zA-ZÀ-Ỹà-ỹ\\s]+");
        }
    }

    // Check DOB
    public static boolean isValidDOB(int DOB) {
        int currentYear = Year.now().getValue();
        return DOB >= 1900 && DOB <= currentYear;
    }

    // Check Address
    public static boolean isValidAdd(String add) {
        return !(add.trim().isEmpty());
    }

    // Check AVG Score
    public static boolean isValidAvgScore(double avgScore) {
        return avgScore >= 0 && avgScore <= 100;
    }
}
