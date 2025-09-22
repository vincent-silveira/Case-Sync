package dao.others;

import utility.database.ConnectionDB;
import data.session.GlobalSession;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class DashboardDAO extends ConnectionDB {

    // dashboard counts for admin
    public static List<String> getAdminDashboardCounts() {
        List<String> counts = new ArrayList<>();

        String officerQuery = "SELECT COUNT(*) FROM officer_details";
        String stationQuery = "SELECT COUNT(*) FROM station_details";
        String complaintQuery = "SELECT COUNT(*) FROM complaint_details";
        String suspectQuery = "SELECT COUNT(*) FROM suspect_details";

        try {
            // Officer count
            try (PreparedStatement stmt = conn.prepareStatement(officerQuery); ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    counts.add(rs.getString(1));
                }
            }

            // Station count
            try (PreparedStatement stmt = conn.prepareStatement(stationQuery); ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    counts.add(rs.getString(1));
                }
            }

            // Complaint count
            try (PreparedStatement stmt = conn.prepareStatement(complaintQuery); ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    counts.add(rs.getString(1));
                }
            }

            // Suspect count
            try (PreparedStatement stmt = conn.prepareStatement(suspectQuery); ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    counts.add(rs.getString(1));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return counts;
    }

    // dashboard counts for officer
    public static List<String> getOfficerDashboardCounts() {
        List<String> counts = new ArrayList<>();
        int stationId = GlobalSession.stationId;
        System.out.println(stationId);
        String complaintQuery = "SELECT COUNT(*) FROM complaint_details WHERE station_id = ?";
        String suspectQuery = """
                            SELECT COUNT(*) 
                            FROM suspect_details sd 
                            JOIN complaint_details cd ON sd.complaint_id = cd.complaint_id 
                            WHERE cd.station_id = ?
                        """;

        String statementQuery = """
                            SELECT COUNT(*) 
                            FROM statement_details wd 
                            JOIN complaint_details cd ON wd.complaint_id = cd.complaint_id 
                            WHERE cd.station_id = ?
                        """;

        String evidenceQuery = """
                            SELECT COUNT(*) 
                            FROM evidence_details ed 
                            JOIN complaint_details cd ON ed.complaint_id = cd.complaint_id 
                            WHERE cd.station_id = ?
                        """;

        try {
            // Complaints
            try (PreparedStatement stmt = conn.prepareStatement(complaintQuery)) {
                stmt.setInt(1, stationId);
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        counts.add(rs.getString(1));
                    }
                }
            }

            // Suspects
            try (PreparedStatement stmt = conn.prepareStatement(suspectQuery)) {
                stmt.setInt(1, stationId);
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        counts.add(rs.getString(1));
                    }
                }
            }

            // Statements
            try (PreparedStatement stmt = conn.prepareStatement(statementQuery)) {
                stmt.setInt(1, stationId);
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        counts.add(rs.getString(1));
                    }
                }
            }

            // Evidences
            try (PreparedStatement stmt = conn.prepareStatement(evidenceQuery)) {
                stmt.setInt(1, stationId);
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        counts.add(rs.getString(1));
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return counts;
    }

    // for charts
    // admin
    public static Map<Integer, Integer> getComplaintsPerMonth() {
        Map<Integer, Integer> map = new LinkedHashMap<>();

        String queryAdmin = """
    SELECT MONTH(date_recorded) AS month_num, COUNT(*) AS count
    FROM complaint_details
    GROUP BY MONTH(date_recorded)
    ORDER BY MONTH(date_recorded);
    """;

        String queryOfficer = """
    SELECT MONTH(date_recorded) AS month_num, COUNT(*) AS count
    FROM complaint_details
    WHERE station_id = ?
    GROUP BY MONTH(date_recorded)
    ORDER BY MONTH(date_recorded);
    """;

        try (
                PreparedStatement ps = GlobalSession.role.equalsIgnoreCase("Admin")
                ? conn.prepareStatement(queryAdmin)
                : conn.prepareStatement(queryOfficer)) {
            if (GlobalSession.role.equalsIgnoreCase("Officer")) {
                ps.setInt(1, GlobalSession.stationId);
            }

            try (ResultSet rs = ps.executeQuery()) {
                // Initialize the map with 0 complaints for all 12 months
                for (int i = 1; i <= 12; i++) {
                    map.put(i, 0); // Default value for all months is 0
                }

                // Populate the map with the actual data from the result set
                while (rs.next()) {
                    int monthNum = rs.getInt("month_num");
                    int count = rs.getInt("count");
                    map.put(monthNum, count);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return map;
    }

    // Method to get pending cases
    public static Map<String, Integer> getPendingCasesOverTime() {
        Map<String, Integer> pendingCasesOverTime = new LinkedHashMap<>();

        java.sql.Date currentDate = new java.sql.Date(System.currentTimeMillis());
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentDate.getTime());
        calendar.add(Calendar.MONTH, -6);  // Go back 6 months
        java.sql.Date startDate = new java.sql.Date(calendar.getTimeInMillis());

        String query = """
        SELECT DATE_FORMAT(date_recorded, '%Y-%m') AS month, COUNT(*) AS pending_count
        FROM complaint_details
        WHERE station_id = ? 
          AND status IN ('Registered', 'Opened', 'In Progress', 'On Hold')
          AND date_recorded BETWEEN ? AND ?
        GROUP BY DATE_FORMAT(date_recorded, '%Y-%m')
        ORDER BY DATE_FORMAT(date_recorded, '%Y-%m')
    """;

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, GlobalSession.stationId);
            ps.setDate(2, startDate);
            ps.setDate(3, currentDate);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String month = rs.getString("month");
                    int count = rs.getInt("pending_count");
                    pendingCasesOverTime.put(month, count);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return pendingCasesOverTime;
    }

    // method to get complaint per month
    public static Map<Integer, Integer> getComplaintsPerMonthForStation() {
        Map<Integer, Integer> map = new LinkedHashMap<>();

        String query = """
        SELECT MONTH(date_recorded) AS month_num, COUNT(*) AS count
        FROM complaint_details
        WHERE station_id = ?
        GROUP BY MONTH(date_recorded)
        ORDER BY MONTH(date_recorded);
    """;

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, GlobalSession.stationId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    map.put(rs.getInt("month_num"), rs.getInt("count"));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return map;
    }

    // Method to get monthly officer joins for the current year
    public static Map<String, Integer> getMonthlyOfficerJoins() {
        Map<String, Integer> map = new HashMap<>();

        // SQL query to get the officer join count for each month (current year)
        String query = """
                   SELECT DATE_FORMAT(date_of_joining, '%Y-%m') AS month, COUNT(*) AS count 
                   FROM officer_details 
                   WHERE YEAR(date_of_joining) = YEAR(CURDATE()) 
                   GROUP BY month 
                   ORDER BY month ASC
                   """;

        try (PreparedStatement ps = conn.prepareStatement(query); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String month = rs.getString("month");
                int count = rs.getInt("count");
                map.put(month, count);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return map;
    }

}
