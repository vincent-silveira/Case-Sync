package dao.base.edit;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import utility.database.ConnectionDB;

public class StationUpdateDAO extends ConnectionDB {

    // Update station name by station ID
    public static boolean updateStationName(Integer stationId, String newStationName) {
        String query = "UPDATE station_details SET station_name = ? WHERE station_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, newStationName);
            ps.setInt(2, stationId);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (Exception e) {
            System.out.println("(Station Update DAO) -> Error while updating station name: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Update station's phone number
    public static boolean updateStationPhoneNumber(Integer stationId, String newPhoneNumber) {
        String query = "UPDATE station_details SET phone = ? WHERE station_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, newPhoneNumber);
            ps.setInt(2, stationId);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.out.println("(Station Update DAO) -> Error while updating station's phone number: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Update station's email
    public static boolean updateStationEmail(Integer stationId, String newEmail) {
        String query = "UPDATE station_details SET email = ? WHERE station_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, newEmail);
            ps.setInt(2, stationId);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.out.println("(Station Update DAO) -> Error while updating station's email: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Update station's address
    public static boolean updateStationAddress(Integer stationId, String state, String city, String district, String pinCode) {
        String query = "UPDATE station_details SET state = ?, city = ?, district = ?, pincode = ? WHERE station_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, state);
            ps.setString(2, city);
            ps.setString(3, district);
            ps.setString(4, pinCode);
            ps.setInt(5, stationId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("(Station Update DAO) -> Error while updating station's address: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Update station's status
    public static boolean updateStationStatus(Integer stationId, String status) {
        String query = "UPDATE station_details SET status = ? WHERE station_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, status);
            ps.setInt(2, stationId);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("(Station Update DAO) -> Error while updating station's status: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

}
