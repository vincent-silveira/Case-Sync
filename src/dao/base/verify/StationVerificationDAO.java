package dao.base.verify;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import utility.database.ConnectionDB;

public class StationVerificationDAO extends ConnectionDB {

    // Check if station exists in the same district
    public static boolean isStationExistsInSameDistrict(String stationName, String district, Integer stationId) {
        String query = "SELECT COUNT(*) FROM station_details WHERE station_name = ? AND district = ?";
        if (stationId != null) {
            query += " AND station_id != ?";
        }

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, stationName);
            ps.setString(2, district);
            if (stationId != null) {
                ps.setInt(3, stationId);
            }

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            System.out.println("Station Verification DAO) -> Error in checking if station exists in the same district: " + e.getMessage());
            e.printStackTrace();
        }

        return false;
    }

    // Check if phone number is used in another station
    public static boolean isPhoneUsedInOtherStations(String phone, Integer stationId) {
        String query = "SELECT COUNT(*) FROM station_details WHERE phone = ?";
        if (stationId != null) {
            query += " AND station_id != ?";
        }

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, phone);
            if (stationId != null) {
                ps.setInt(2, stationId);
            }

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            System.out.println("(Station Verification DAO) -> Error in checking if phone is used in other stations: " + e.getMessage());
            e.printStackTrace();
        }

        return false;
    }

    // Check if phone number is used as a person's phone number
    public static boolean isPhoneUsedAsPersonsPhone(String phone) {
        String query = "SELECT COUNT(*) FROM personal_details WHERE phone = ?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, phone);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            System.out.println("(Station Verification DAO) -> Error in checking if phone is used as a person's phone number: " + e.getMessage());
            e.printStackTrace();
        }

        return false;
    }

    // Check if the email is used in another station
    public static boolean isEmailUsedInOtherStations(String email, Integer stationId) {
        String query = "SELECT COUNT(*) FROM station_details WHERE email = ?";
        if (stationId != null) {
            query += " AND station_id != ?";
        }

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, email);
            if (stationId != null) {
                ps.setInt(2, stationId);
            }

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            System.out.println("Station Verification DAO) -> Error in checking if email is used in other stations: " + e.getMessage());
            e.printStackTrace();
        }

        return false;
    }

    // Check if the email is used as a person's email
    public static boolean isEmailUsedAsPersonsEmail(String email) {
        String query = "SELECT COUNT(*) FROM personal_details WHERE email = ?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            System.out.println("Station Verification DAO) -> Error in checking if email is used as a person's email: " + e.getMessage());
            e.printStackTrace();
        }

        return false;
    }

    // Check if you can delete Station
    public static boolean isStationDeletable(Integer stationId) {
        // SQL query to check for foreign key references in officer_details and complaint_details
        String query = """
                       SELECT COUNT(*) FROM officer_details WHERE station_id = ? UNION 
                       SELECT COUNT(*) FROM complaint_details WHERE station_id = ?;
                       """;

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, stationId);  
            ps.setInt(2, stationId);  

            try (ResultSet rs = ps.executeQuery()) {
                int count = 0;
                while (rs.next()) {
                    count += rs.getInt(1);  
                }

                
                return count == 0; 
            }
        } catch (SQLException e) {
            
            System.err.println("(Station Verification DAO) -> Error checking if station can be deleted:: " + e.getMessage());
        }

        return false; // Default return if an error occurs
    }

}
