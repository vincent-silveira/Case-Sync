package dao.base.edit;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import utility.database.ConnectionDB;
import utility.database.DateUtil;

public class OfficerUpdateDAO extends ConnectionDB {

    // Update officer's name and person ID
    public static boolean updateOfficersNameAndPersonId(Integer officerId, String newPersonId) {
        String query = "UPDATE officer_details SET person_id = ? WHERE officer_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, newPersonId);
            ps.setInt(2, officerId);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.out.println("(Officer Update DAO) -> Error in updating officer's name and person ID: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Update officer's station name and station ID
    public static boolean updateOfficerStationNameAndStationId(Integer officerId, Integer newStationId) {
        String query = "UPDATE officer_details SET station_id = ? WHERE officer_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, newStationId);
            ps.setInt(2, officerId);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.out.println("(Officer Update DAO) -> Error in updating officer's station name and station ID: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Update officer's badge number
    public static boolean updateOfficersBadgeNumber(Integer officerId, String newBadgeNumber) {
        String query = "UPDATE officer_details SET badge_number = ? WHERE officer_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, newBadgeNumber);
            ps.setInt(2, officerId);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.out.println("(Officer Update DAO) -> Error in updating officer's badge number: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Update officer's rank
    public static boolean updateOfficersRank(Integer officerId, String newRank) {
        String query = "UPDATE officer_details SET rank_name = ? WHERE officer_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, newRank);
            ps.setInt(2, officerId);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.out.println("(Officer Update DAO) -> Error in updating officer's rank: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Update officer's date of joining
    public static boolean updateJoiningDate(Integer officerId, String newDateStr) {
        String query = "UPDATE officer_details SET date_of_joining = ? WHERE officer_id = ?";

        // Using the getFormattedDate() method to get java.sql.Date
        java.sql.Date sqlDate = new DateUtil().sqlDate(newDateStr);

        if (sqlDate == null) {
            System.out.println("Invalid date format, update aborted.");
            return false;
        }

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setDate(1, sqlDate);
            ps.setInt(2, officerId);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.out.println("(Officer Update DAO) -> Error in updating officer's joining date: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Update officer's status
    public static boolean updateOfficersStatus(Integer officerId, String newStatus) {
        String query = "UPDATE officer_details SET status = ? WHERE officer_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, newStatus);
            ps.setInt(2, officerId);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.out.println("(Officer Update DAO) -> Error in updating officer's status: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

}
