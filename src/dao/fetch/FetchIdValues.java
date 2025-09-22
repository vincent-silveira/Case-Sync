package dao.fetch;

import utility.database.ConnectionDB;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class FetchIdValues extends ConnectionDB {

    /*==========Station Details============*/
    // Get station ID by station name and district
    public static Integer getStationIdByStationNameAndDistrict(String stationNameDistrict) {
        if (stationNameDistrict == null || stationNameDistrict.trim().isEmpty()) {
            return null;
        }

        String query = "SELECT station_id FROM station_details WHERE CONCAT_WS(' - ', TRIM(station_name), TRIM(district)) = ?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, stationNameDistrict.trim());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("station_id");
                }
            }
        } catch (SQLException e) {
            System.out.println("(Fetch Id Values) -> Error in fetching station id by station name and district: " + e.getMessage());
            e.printStackTrace();
        }

        return null;
    }

    // Fetches complaint ID by topic and station (excluding 'Resolved', 'Closed', 'Rejected').
    public static Integer getComplaintIdByTopic(Integer stationId, String topic) {
        String query = """
            SELECT complaint_id FROM complaint_details
            WHERE station_id = ? AND topic = ? AND status NOT IN ('Resolved', 'Closed', 'Rejected')
            LIMIT 1
        """;

        
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, stationId);
            ps.setString(2, topic);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("complaint_id");
                }
            }
        } catch (SQLException e) {
            System.out.println("(Fetch Id Values) -> Error fetching complaint ID by topic: " + e.getMessage());
            e.printStackTrace();
        }

        return null;
    }

}
