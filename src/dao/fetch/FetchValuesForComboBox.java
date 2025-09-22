package dao.fetch;

import utility.database.ConnectionDB;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FetchValuesForComboBox extends ConnectionDB {

    /*==========Station Details============*/
    // Get all stations with their respective districts
    public static List<String> fetchAllStationsWithDistrictsList() {
        List<String> stationList = new ArrayList<>();
        String query = "SELECT station_name, district FROM station_details ORDER BY station_name";

        try (PreparedStatement ps = conn.prepareStatement(query); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String stationName = rs.getString("station_name");
                String districtName = rs.getString("district");
                stationList.add(stationName + " - " + districtName);
            }
        } catch (SQLException e) {
            System.out.println("(Fetch Values for combo box) -> Error fetching stations with districts: " + e.getMessage());
            e.printStackTrace();
        }

        return stationList;
    }

    /*==========Person Details============*/
    // Get names of people who are not officers
    public static List<String> fetchNonOfficerFullNameList() {
        List<String> personList = new ArrayList<>();

        String query = """
        SELECT DISTINCT CONCAT(p.first_name, IF(p.middle_name IS NOT NULL AND p.middle_name != '', CONCAT(' ', p.middle_name), ''), ' ', p.last_name) AS full_name
        FROM personal_details p
        WHERE p.person_id NOT IN (SELECT person_id FROM officer_details)
    """;

        try (PreparedStatement ps = conn.prepareStatement(query); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String fullName = rs.getString("full_name");
                if (fullName != null && !fullName.isBlank()) {

                    personList.add(fullName);
                }
            }
        } catch (SQLException e) {
            System.out.println("(Fetch Values for combo box) -> Error fetching non-officer names:  " + e.getMessage());
            e.printStackTrace();
        }

        return personList;
    }

    // Get all person names in the form of a list
    public static List<String> fetchAllPersonFullNameList() {

        List<String> personList = new ArrayList<>();

        String query = """
        SELECT DISTINCT CONCAT(p.first_name, IF(p.middle_name IS NOT NULL AND p.middle_name != '', CONCAT(' ', p.middle_name), ''), ' ', p.last_name) AS full_name
        FROM personal_details p
    """;

        try (PreparedStatement ps = conn.prepareStatement(query); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String fullName = rs.getString("full_name");
                if (fullName != null && !fullName.isBlank()) {

                    personList.add(fullName.trim());
                }
            }
        } catch (SQLException e) {
            System.out.println("(Fetch Values for combo box) -> Error fetching all person names: " + e.getMessage());
            e.printStackTrace();
        }

        return personList;
    }

    // Get all person IDs related to the full name
    public static List<String> fetchPersonIdsByFullNameList(String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) {
            return null;
        }

        List<String> personIdsList = new ArrayList<>();

        String query = """
                       SELECT person_id FROM personal_details 
                       WHERE CONCAT(first_name, IF(middle_name IS NOT NULL AND middle_name != '', CONCAT(' ', middle_name), ''), ' ', last_name) = ? 
                       """;

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, fullName.trim());
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    personIdsList.add(rs.getString("person_id"));
                }
            }
        } catch (SQLException e) {
            System.out.println("(FetchValuesForComboBox) -> Error fetching person IDs by full name: " + e.getMessage());
            e.printStackTrace();
        }

        return personIdsList;
    }

    /*==========Complaint Details============*/
    // Fetches active complaint topics for a given station (excluding'Resolved', 'Closed', 'Rejected').
    public static List<String> getComplaintTopicList(Integer stationId) {
        List<String> topicList = new ArrayList<>();
        String query = """
            SELECT topic FROM complaint_details
            WHERE station_id = ? AND status NOT IN ('Resolved', 'Closed', 'Rejected')
            ORDER BY topic""";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, stationId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    topicList.add(rs.getString("topic"));
                }
            }

        } catch (SQLException e) {
            System.err.println("(Fetch Values For Combo box) Error fetching complaint topics: " + e.getMessage());
            e.printStackTrace();
        }

        return topicList;
    }
}
