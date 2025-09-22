package dao.base.verify;

import utility.database.ConnectionDB;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class OfficerVerificationDAO extends ConnectionDB {

    // Check if officer exists by person ID, optionally excluding the given officer ID
    public static boolean isOfficerExistsByPersonId(String personId, Integer officerId) {
        String query = "SELECT COUNT(*) FROM officer_details WHERE person_id = ?";

        // Add condition to the query if officerId is not null
        if (officerId != null) {
            query += " AND officer_id != ?";
        }

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, personId.trim());

            // Set officerId parameter only if it's not null
            if (officerId != null) {
                ps.setInt(2, officerId);
            }

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            System.out.println("(Verify DAO) -> Error in checking if officer exists by person ID (handling null officerId): " + e.getMessage());
            e.printStackTrace();
        }

        return false;
    }

    // Check if officer with same badge number exists in database
    public static boolean isOfficerExistsByBadgeNumber(String badgeNumber, Integer officerId) {
        String query = "SELECT COUNT(*) FROM officer_details WHERE badge_number = ?";

        if (officerId != null) {
            query += " AND officer_id != ?";
        }

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, badgeNumber.trim());

            if (officerId != null) {
                ps.setInt(2, officerId);
            }

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            System.out.println("(Verify DAO) -> Error in checking that office exists by batch number: " + e.getMessage());
            e.printStackTrace();
        }

        return false;
    }

    // Check if you can delete officer
    public static boolean isOfficerDeletable(int officerId) {

        String query = """
                   SELECT COUNT(*) FROM complaint_details WHERE recorded_by = ? UNION
                   SELECT COUNT(*) FROM evidence_details WHERE recorded_by = ? UNION
                   SELECT COUNT(*) FROM statement_details WHERE recorded_by = ?;
                   """;

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, officerId);
            ps.setInt(2, officerId);
            ps.setInt(3, officerId);

            try (ResultSet rs = ps.executeQuery()) {
                int count = 0;
                while (rs.next()) {
                    count += rs.getInt(1);
                }

                return count == 0;
            }
        } catch (SQLException e) {
            System.out.println("(Officer Verification DAO) -> Error checking if officer can be deleted:: " + e.getMessage());
        }

        return false;
    }

}
