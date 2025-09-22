package data.session;

import javax.swing.JPanel;

public class GlobalSession {

    public static String role;
    public static String currentUser;
    public static String currentUserImage;
    public static Integer officerId;
    public static Integer stationId;
    public static JPanel currentPanel;
    public static String currentPanelName;
    public static String searchQuery;
    
    public static int officerPage = 1;
    public static int stationPage = 1;
    public static int complaintPage = 1;
    public static int suspectPage = 1;
    public static int statementPage = 1;
    public static int evidencePage = 1;

    public static boolean isViewingComplaints = false;
    public static void clearGlobalSession() {
        role = null;
        currentUser = null;
        currentUserImage = null;
        officerId = null;
        stationId = null;
        currentPanel = null;
        currentPanelName = null;
        isViewingComplaints = false;
    }

    public static void resetPages() {
        officerPage = 1;
        stationPage = 1;
        complaintPage = 1;
        suspectPage = 1;
        statementPage = 1;
        evidencePage = 1;
    }

    public static int getPage(String key) {
        return switch (key.toLowerCase()) {
            case "officer" -> officerPage;
            case "station" -> stationPage;
            case "complaint" -> complaintPage;
            case "suspect" -> suspectPage;
            case "statement" -> statementPage;
            case "evidence" -> evidencePage;
            default -> 1;
        };
    }
    public static void resetSearchQuery(){
        searchQuery = null;
    }
}
