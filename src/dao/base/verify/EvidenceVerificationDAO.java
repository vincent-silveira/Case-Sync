package dao.base.verify;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import utility.database.ConnectionDB;

public class EvidenceVerificationDAO extends ConnectionDB {

    // Check if an evidence already exists by complaintId, title, evidence type, and storage location (excluding current evidenceId if editing)
    public static boolean isEvidenceDuplicate(Integer complaintId, String title, String type, String storageLocation, Integer evidenceId) {
        String query = "SELECT COUNT(*) FROM evidence_details WHERE complaint_id = ? AND title = ? AND type = ? AND storage_location = ?";
        if (evidenceId != null) {
            query += " AND evidence_id != ?";
        }

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, complaintId);
            ps.setString(2, title);
            ps.setString(3, type);
            ps.setString(4, storageLocation);

            if (evidenceId != null) {
                ps.setInt(5, evidenceId);
            }

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            System.out.println("(Evidence Verification DAO) -> Error in checking if evidence is duplicate (edit mode): " + e.getMessage());
            e.printStackTrace();
        }

        return false;
    }

}
