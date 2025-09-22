package dao.base.edit;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import utility.database.ConnectionDB;

public class EvidenceUpdateDAO extends ConnectionDB {

    // Update evidence title
    public static boolean updateEvidenceTitle(Integer evidenceId, String newTitle) {
        String query = "UPDATE evidence_details SET title = ? WHERE evidence_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, newTitle);
            ps.setInt(2, evidenceId);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("(Evidence Update DAO) -> Error while updating evidence title: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Update evidence description
    public static boolean updateEvidenceDescription(Integer evidenceId, String newDescription) {
        String query = "UPDATE evidence_details SET description = ? WHERE evidence_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, newDescription);
            ps.setInt(2, evidenceId);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("(Evidence Update DAO) -> Error while updating evidence description: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Update evidence type
    public static boolean updateEvidenceType(Integer evidenceId, String newType) {
        String query = "UPDATE evidence_details SET type = ? WHERE evidence_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, newType);
            ps.setInt(2, evidenceId);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("(Evidence Update DAO) -> Error while updating evidence type: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Update evidence storage location
    public static boolean updateEvidenceStorageLocation(Integer evidenceId, String newLocation) {
        String query = "UPDATE evidence_details SET storage_location = ? WHERE evidence_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, newLocation);
            ps.setInt(2, evidenceId);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("(Evidence Update DAO) -> Error while updating evidence storage location: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Update evidence's complaint
    public static boolean updateEvidenceComplaint(Integer evidenceId, Integer newComplaintId) {
        String query = "UPDATE evidence_details SET complaint_id = ? WHERE evidence_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, newComplaintId);
            ps.setInt(2, evidenceId);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("(Evidence Update DAO) -> Error while updating evidence complaint: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Update evidence's person
    public static boolean updateEvidencePerson(Integer evidenceId, String newPersonId) {
        String query = "UPDATE evidence_details SET person_id = ? WHERE evidence_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, newPersonId);
            ps.setInt(2, evidenceId);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("(Evidence Update DAO) -> Error while updating evidence person: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}
