package dao.base.edit;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import utility.database.ConnectionDB;

public class SuspectUpdateDAO extends ConnectionDB {

    // Update suspect's person ID for a specific complaint
    public static boolean updateSuspectPersonId(Integer suspectId, String newPersonId) {
        String query = "UPDATE suspect_details SET person_id = ? WHERE suspect_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, newPersonId);
            ps.setInt(2, suspectId);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("(Suspect Update DAO) -> Error while updating suspect's person ID: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Update suspect's complaint ID (usually for reassignment)
    public static boolean updateSuspectComplaintId(Integer suspectId, Integer newComplaintId) {
        String query = "UPDATE suspect_details SET complaint_id = ? WHERE suspect_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, newComplaintId);
            ps.setInt(2, suspectId);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("(Suspect Update DAO) -> Error while updating suspect's complaint ID: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}
