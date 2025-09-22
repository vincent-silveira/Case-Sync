package dao.base.verify;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import utility.database.ConnectionDB;

public class ComplaintVerificationDAO extends ConnectionDB {

    //Checks if a complaint topic already exists for a station (excluding 'Resolved', 'Closed', 'Rejected' statuses and optionally a complaintId).
    public static boolean isComplaintTopicDuplicateForStation(Integer stationId, String topic, Integer complaintId) {
        String query = """ 
                       SELECT COUNT(*) FROM complaint_details WHERE
                       station_id = ? AND topic = ? AND status NOT IN ('Resolved', 'Closed', 'Rejected') 
                       """;

        if (complaintId != null) {
            query += " AND complaint_id != ?";
        }

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, stationId);
            ps.setString(2, topic);
            if (complaintId != null) {
                ps.setInt(3, complaintId);
            }

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.out.println("(ComplaintVerificationDAO) -> Error in checking complaint topic already exists for a station: " + e.getMessage());
            e.printStackTrace();
        }

        return false;
    }

    // Checks if a complaint with the same complainant_id, complaint type, and description already exists (excluding the current complaint for editing)
    public static boolean isComplaintDuplicate(String complainantId, String complaintType, String description, Integer complaintId) {
        String query = """
                   SELECT COUNT(*) FROM complaint_details WHERE
                   person_id = ? AND type = ? AND description = ? AND status NOT IN ('Resolved', 'Closed', 'Rejected') 
                   """;

        if (complaintId != null) {
            query += " AND complaint_id != ?";
        }

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, complainantId);
            ps.setString(2, complaintType);
            ps.setString(3, description);

            if (complaintId != null) {
                ps.setInt(4, complaintId);
            }

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.out.println("(ComplaintVerificationDAO) -> Error in checking if complaint is duplicate: " + e.getMessage());
            e.printStackTrace();
        }

        return false;
    }

    // Checks if you can delete a complaint
    public static boolean isComplaintDeletable(Integer complaintId) {
        String query = """
                   SELECT COUNT(*) FROM suspect_details WHERE complaint_id = ? UNION
                   SELECT COUNT(*) FROM statement_details WHERE complaint_id = ? UNION
                   SELECT COUNT(*) FROM evidence_details WHERE complaint_id = ?;
                   """;

        try (PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, complaintId);
            ps.setInt(2, complaintId);
            ps.setInt(3, complaintId);

            try (ResultSet rs = ps.executeQuery()) {
                int count = 0;
                while (rs.next()) {
                    count += rs.getInt(1);
                }

                return count == 0;
            }
        } catch (SQLException e) {
            System.out.println("(Complaint Verification DAO) -> Error checking if complaint can be deleted:: " + e.getMessage());
        }

        return false;
    }

}
