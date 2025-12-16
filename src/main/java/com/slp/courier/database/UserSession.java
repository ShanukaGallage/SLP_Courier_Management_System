package com.slp.courier.database;

public class UserSession {
    private static int officeId;       
    private static String officeName;  
    private static String district;    

    // Save user details when they log in
    public static void startSession(int id, String name, String dist) {
        officeId = id;
        officeName = name;
        district = dist;
    }

    // Getters so other screens can use them
    public static int getOfficeId() { return officeId; }
    public static String getOfficeName() { return officeName; }
    public static String getDistrict() { return district; }
    
    // Clear session on logout
    public static void cleanSession() {
        officeId = 0;
        officeName = null;
        district = null;
    }
}