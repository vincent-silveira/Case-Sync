package dao.base.edit;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import utility.database.ConnectionDB;

public class ComplaintUpdateDAO extends ConnectionDB {

    // Update complainant's person ID in a complaint
    public static boolean updateComplainantPersonId(Integer complaintId, String newPersonId) {
        String query = "UPDATE complaint_details SET person_id = ? WHERE complaint_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, newPersonId);
            ps.setInt(2, complaintId);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("(Complainant Update DAO) -> Error while updating complainant's person ID: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Update complaint's topic
    public static boolean updateComplaintTopic(Integer complaintId, String newTopic) {
        String query = "UPDATE complaint_details SET topic = ? WHERE complaint_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, newTopic);
            ps.setInt(2, complaintId);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("(Complaint Update DAO) -> Error while updating complaint's topic: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Update complaint's type
    public static boolean updateComplaintType(Integer complaintId, String newComplaintType) {
        String query = "UPDATE complaint_details SET type = ? WHERE complaint_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, newComplaintType);
            ps.setInt(2, complaintId);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("(Complaint Update DAO) -> Error while updating complaint's type: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Update complaint's description
    public static boolean updateComplaintDescription(Integer complaintId, String newDescription) {
        String query = "UPDATE complaint_details SET description = ? WHERE complaint_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, newDescription);
            ps.setInt(2, complaintId);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("(Complaint Update DAO) -> Error while updating complaint's description: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Update complaint's status
    public static boolean updateComplaintStatus(Integer complaintId, String newStatus) {
        String query = "UPDATE complaint_details SET status = ? WHERE complaint_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, newStatus);
            ps.setInt(2, complaintId);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("(Complaint Update DAO) -> Error while updating complaint's status: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Update complaint's assigned station
    public static boolean updateComplaintStation(Integer complaintId, Integer newStationId) {
        String query = "UPDATE complaint_details SET station_id = ? WHERE complaint_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, newStationId);
            ps.setInt(2, complaintId);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("(Complaint Update DAO) -> Error while updating complaint's station: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}
