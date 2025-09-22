package dao.fetch;

import utility.database.ConnectionDB;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class FetchIndividualValues extends ConnectionDB {

    // Get photo by person ID
    public static String getPhotoByPersonId(String personId) {
        if (personId == null || personId.trim().isEmpty()) {
            return null;
        }
        String query = "SELECT photo FROM personal_details WHERE person_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, personId.trim());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("photo");
                }
            }
        } catch (SQLException e) {
            System.out.println("(FetchIdValues) -> Error in fetching photo by person id: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }
}
