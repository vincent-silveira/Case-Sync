package dao.base.verify;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import utility.database.ConnectionDB;

public class SuspectVerificationDAO extends ConnectionDB {

    // Check if a suspect already exists for a complaint
    public static boolean isSuspectDuplicate(Integer complaintId, String personId, Integer suspectId) {
        String query = "SELECT COUNT(*) FROM suspect_details WHERE complaint_id = ? AND person_id = ?";
        if (suspectId != null) {
            query += " AND suspect_id != ?";
        }

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, complaintId);
            ps.setString(2, personId);
            if (suspectId != null) {
                ps.setInt(3, suspectId);
            }

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            System.out.println("(Suspect Verification DAO) -> Error in checking if suspect is duplicate: " + e.getMessage());
            e.printStackTrace();
        }

        return false;
    }

}
